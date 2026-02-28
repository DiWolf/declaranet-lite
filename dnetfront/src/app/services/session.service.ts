import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { BehaviorSubject, Observable } from 'rxjs';
import { map, first } from 'rxjs/operators';
import { Session } from '../interfaces/session';
import { DatosPersonales } from '../interfaces/datosPersonales';
import { Idle } from '@ng-idle/core';
import { Router } from '@angular/router';
import { environment } from 'src/environments/environment';

@Injectable({
  providedIn: 'root'
})
export class SessionService {

  private currentUserSubject: BehaviorSubject<Session>;
  public currentUser: Observable<Session>;

  /** Timer handle for proactive token auto-renewal */
  private renewalTimer: any = null;

  /** Renewal interval: 10 minutes (token lifetime is 15 min) */
  private readonly RENEWAL_INTERVAL_MS = 10 * 60 * 1000;

  constructor(private http: HttpClient,
    private router: Router,
    // private bnIdle: BnNgIdleService,
    private idle: Idle) {

    this.currentUserSubject = new BehaviorSubject<Session>(JSON.parse(sessionStorage.getItem('currentUser')));
    this.currentUser = this.currentUserSubject.asObservable();
    // If there is already a session (e.g. page reload), start the auto-renewal timer
    if (sessionStorage.getItem('auth')) {
      this.startAutoRenewal();
    }
  }

  public get currentUserValue(): Session {
    return this.currentUserSubject.value;
  }

  login(token: string, datosPersonales: DatosPersonales) {
    // store user details and jwt token in local storage to keep user logged in between page refreshes
    const session1: Session = {
      auth: token,
      datosPersonales
    };
    sessionStorage.setItem('currentUser', JSON.stringify(session1));
    sessionStorage.setItem('auth', session1.auth);
    this.currentUserSubject.next(session1);
    this.startAutoRenewal();
  }

  /**
   * Starts a periodic timer that renews the JWT every RENEWAL_INTERVAL_MS milliseconds.
   * This ensures the token is always fresh while the user is actively working,
   * preventing "IMPOSIBLE_RENOVAR" errors when Guardar is clicked after a long form fill.
   */
  startAutoRenewal() {
    this.stopAutoRenewal();
    this.renewalTimer = setInterval(() => {
      const auth = sessionStorage.getItem('auth');
      if (auth) {
        this.renovarToken().subscribe(
          () => console.log('[SessionService] Token auto-renovado'),
          err => console.warn('[SessionService] No se pudo auto-renovar el token:', err)
        );
      }
    }, this.RENEWAL_INTERVAL_MS);
  }

  /** Stops the auto-renewal timer (called on logout). */
  stopAutoRenewal() {
    if (this.renewalTimer !== null) {
      clearInterval(this.renewalTimer);
      this.renewalTimer = null;
    }
  }

  renovarToken() {
    const headersObject = new HttpHeaders();
    const Auth = `${sessionStorage.getItem('auth')}`;
    // tslint:disable-next-line: max-line-length
    return this.http.post<any>(`${environment.API_RENOVAR}`, JSON.stringify(Auth.replace('Bearer ', '')), { observe: 'response' })
      .pipe(map(data => {
        console.log(data);
        if (data.status === 200) {
          if (data.body === 'IMPOSIBLE_RENOVAR') {
            // Token is unrecoverable (missing claims or malformed) — force re-login
            console.warn('[SessionService] IMPOSIBLE_RENOVAR — sesión inválida, redirigiendo al login');
            this.stopAutoRenewal();
            sessionStorage.clear();
            localStorage.clear();
            this.currentUserSubject.next(null);
            this.router.navigate(['/system-log-in']);
            throw new Error('IMPOSIBLE_RENOVAR');
          }
          const session1: Session = JSON.parse(sessionStorage.getItem('currentUser'));
          session1.auth = `Bearer ${data.body}`;
          sessionStorage.setItem('currentUser', JSON.stringify(session1));
          sessionStorage.setItem('auth', session1.auth);
          this.currentUserSubject.next(session1);
          this.idle.watch();
        }
        return data;
      }));
  }


  logout() {
    // remove user from local storage and set current user to null
    this.stopAutoRenewal();
    sessionStorage.removeItem('currentUser');
    this.currentUserSubject.next(null);
    sessionStorage.clear();
    localStorage.clear();
    const data = {
      status: 200,
    };
    return data;
  }

  async getApiArgs(arg: string) {
    const obj = JSON.parse(arg);
    if (obj.API_BASE) {
      return obj;
    } else {
      return this.http.get<any>(`${obj}`, { observe: 'response' })
        .pipe(map(data => {
          console.log(data);
          if (data.status === 200) {

          }
          return data;
        }));
    }
  }

}
