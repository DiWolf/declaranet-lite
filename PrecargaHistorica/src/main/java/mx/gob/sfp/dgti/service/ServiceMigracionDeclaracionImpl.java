package mx.gob.sfp.dgti.service;


import io.vertx.core.CompositeFuture;
import io.vertx.core.Future;
import io.vertx.core.Promise;
import io.vertx.core.Vertx;
import io.vertx.core.json.JsonObject;
import io.vertx.core.logging.Logger;
import io.vertx.core.logging.LoggerFactory;
import mx.gob.sfp.dgti.daopxy.DAOMigracionDeclaracionInterface;
import mx.gob.sfp.dgti.migracion.helper.CrearModulosHelper;

import static mx.gob.sfp.dgti.util.Constantes.PROP_DECLARACION;

public class ServiceMigracionDeclaracionImpl implements ServiceMigracionDeclaracionInterface {

	private static final Logger LOGGER = LoggerFactory.getLogger(ServiceMigracionDeclaracionImpl.class);
	private static DAOMigracionDeclaracionInterface daoDecla;

	/**
	 * Constructor de la clase, recibe ub objecto Vertx
	 * 
	 * @param vertx
	 */
	public ServiceMigracionDeclaracionImpl(Vertx vertx) {
		daoDecla = DAOMigracionDeclaracionInterface.create(vertx);
	}

	@SuppressWarnings("deprecation")
	@Override
	public Future<JsonObject> generarJsonDeclaracion(int numDeclaracion) {
		Promise<JsonObject> declaracion = Promise.promise();
		Promise<JsonObject> parejasYDepsEconomicos = Promise.promise();
		Promise<JsonObject> mueblesInmueblesVehiculos = Promise.promise();
		Promise<JsonObject> moduloCurricular = Promise.promise();
		Promise<JsonObject> moduloExperiencia = Promise.promise();
		Promise<JsonObject> moduloDatosParejas = Promise.promise();
		Promise<JsonObject> moduloDatosDepEconomicos = Promise.promise();
		Promise<JsonObject> moduloInversiones = Promise.promise();
		Promise<JsonObject> moduloAdeudosPasivos = Promise.promise();
		Promise<JsonObject> moduloBienesMuebles = Promise.promise();
		Promise<JsonObject> moduloBIenesInmuebles = Promise.promise();
		Promise<JsonObject> moduloVehiculos = Promise.promise();
		
		daoDecla.obtenerDatosCurriculares(numDeclaracion).onComplete(curricular ->{
			if(curricular.succeeded()) {
				moduloCurricular.complete(CrearModulosHelper.crearJsonDatosCurriculares(curricular.result()));
			} else {
				LOGGER.info(curricular.cause().getMessage());
				moduloCurricular.fail(curricular.cause().getMessage());
			}
		});
		
		daoDecla.obtenerExperienciaLaboral(numDeclaracion).onComplete(experiencia ->{
			if(experiencia.succeeded()) {
				moduloExperiencia.complete(CrearModulosHelper.crearJsonExperienciaLaboral(experiencia.result()));
			}else {
				LOGGER.info(experiencia.cause().getMessage());
				moduloExperiencia.fail(experiencia.cause().getMessage());
			}
		});
		
		daoDecla.obtenerDatosParejas(numDeclaracion).onComplete(pareja ->{
			if(pareja.succeeded()) {
				moduloDatosParejas.complete(CrearModulosHelper.crearJsonDatosParejas(pareja.result()));
			} else {
				LOGGER.info(pareja.cause().getMessage());
				moduloDatosParejas.fail(pareja.cause().getMessage());
			}
		});
		
		daoDecla.obtenerDependientesEconomicos(numDeclaracion).onComplete(dependientes ->{
			if(dependientes.succeeded()) {
				moduloDatosDepEconomicos.complete(CrearModulosHelper.crearJsonDatosDependientesEconomicos(dependientes.result()));
			} else {
				LOGGER.info(dependientes.cause().getMessage());
				moduloDatosDepEconomicos.fail(dependientes.cause().getMessage());
			}
		});
		
		daoDecla.obtenerInversionesCuentasValores(numDeclaracion).onComplete(inversiones ->{
			if(inversiones.succeeded()) {
				moduloInversiones.complete(CrearModulosHelper.crearJsonInversiones(inversiones.result()));
			} else {
				LOGGER.info(inversiones.cause().getMessage());
				moduloInversiones.fail(inversiones.cause().getMessage());
			}
		});
		
		daoDecla.obtenerAdeudosPasivos(numDeclaracion).onComplete(adeudos ->{
			if(adeudos.succeeded()) {
				moduloAdeudosPasivos.complete(CrearModulosHelper.crearJsonAdeudosPasivos(adeudos.result()));
			} else {
				LOGGER.info(adeudos.cause().getMessage());
				moduloAdeudosPasivos.fail(adeudos.cause().getMessage());
			}
		});
		
		daoDecla.obtenerBienesMuebles(numDeclaracion).onComplete(muebles ->{
			if(muebles.succeeded()) {
				moduloBienesMuebles.complete(CrearModulosHelper.crearJsonBienesMuebles(muebles.result()));
			} else {
				LOGGER.info(muebles.cause().getMessage());
				moduloBienesMuebles.fail(muebles.cause().getMessage());
			}
		});
		
		daoDecla.obtenerBienesInmubeles(numDeclaracion).onComplete(inmuebles ->{
			if(inmuebles.succeeded()) {
				moduloBIenesInmuebles.complete(CrearModulosHelper.crearJsonBienesInmuebles(inmuebles.result()));
			} else {
				LOGGER.info(inmuebles.cause().getMessage());
				moduloBIenesInmuebles.fail(inmuebles.cause().getMessage());
			}
		});
		
		daoDecla.obtenerVehiculos(numDeclaracion).onComplete(vehiculos ->{
			if(vehiculos.succeeded()) {
				moduloVehiculos.complete(CrearModulosHelper.crearJsonVehiculos(vehiculos.result()));
			} else {
				LOGGER.info(vehiculos.cause().getMessage());
				moduloVehiculos.fail(vehiculos.cause().getMessage());
			}
		});
		
		CompositeFuture.all(moduloBienesMuebles.future() , moduloBIenesInmuebles.future() , moduloVehiculos.future()).onComplete(bienesYVehiculos ->{
			if(bienesYVehiculos.succeeded()) {
				mueblesInmueblesVehiculos.handle(Future.succeededFuture(new JsonObject()
						.mergeIn(moduloBienesMuebles.future().result())
		 				.mergeIn(moduloBIenesInmuebles.future().result())
		 				.mergeIn(moduloVehiculos.future().result())));
			}else {
				 LOGGER.info(bienesYVehiculos.cause().getMessage());
				 mueblesInmueblesVehiculos.fail(parejasYDepsEconomicos.future().cause().getMessage());
			}
		});
		
		CompositeFuture.all(moduloDatosParejas.future(),moduloDatosDepEconomicos.future()).onComplete(parejaDeps ->{
			if(parejaDeps.succeeded()) {
				parejasYDepsEconomicos.handle(Future.succeededFuture(new JsonObject().mergeIn(moduloDatosParejas.future().result())
		 				.mergeIn(moduloDatosDepEconomicos.future().result())));
			}else {
				 LOGGER.info(parejaDeps.cause().getMessage());
				 declaracion.fail(parejaDeps.cause().getMessage());
			}
		});
		
		 CompositeFuture.all(moduloCurricular.future(), moduloExperiencia.future(), moduloInversiones.future(), parejasYDepsEconomicos.future(),moduloAdeudosPasivos.future(), mueblesInmueblesVehiculos.future() ).onComplete(decla->{
			 
			 if(decla.succeeded()) {
				 declaracion.handle(Future.succeededFuture(new JsonObject().put(PROP_DECLARACION, new JsonObject()
						 				.mergeIn(moduloCurricular.future().result())
						 				.mergeIn(moduloExperiencia.future().result())
						 				.mergeIn(parejasYDepsEconomicos.future().result())
						 				.mergeIn(moduloInversiones.future().result())
						 				.mergeIn(moduloAdeudosPasivos.future().result())
						 				.mergeIn(mueblesInmueblesVehiculos.future().result())
						 				.mergeIn(CrearModulosHelper.crearModulosNoPrecargados()))));
			 }else {
				 LOGGER.info(decla.cause().getMessage());
				 declaracion.fail(decla.cause().getMessage());
			 }
		 });
		return declaracion.future();
	}

}
