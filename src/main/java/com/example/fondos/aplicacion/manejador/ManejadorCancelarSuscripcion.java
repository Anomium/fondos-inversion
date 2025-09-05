package com.example.fondos.aplicacion.manejador;

import com.example.fondos.aplicacion.ComandoTransaccion;
import com.example.fondos.aplicacion.fabrica.FabricaTransaccion;
import com.example.fondos.comun.ComandoRespuesta;
import com.example.fondos.comun.manejador.ManejadorComandoRespuesta;
import com.example.fondos.dominio.entidad.transaccion.Transaccion;
import com.example.fondos.dominio.servicio.ServicioCancelarSuscripcion;
import org.springframework.stereotype.Component;

@Component
public class ManejadorCancelarSuscripcion implements ManejadorComandoRespuesta<ComandoTransaccion, ComandoRespuesta<Long>> {

    private final FabricaTransaccion fabricaTransaccion;
    private final ServicioCancelarSuscripcion servicioCancelarSuscripcion;

    public ManejadorCancelarSuscripcion(FabricaTransaccion fabricaTransaccion, ServicioCancelarSuscripcion servicioCancelarSuscripcion) {
        this.fabricaTransaccion = fabricaTransaccion;
        this.servicioCancelarSuscripcion = servicioCancelarSuscripcion;
    }

    @Override
    public ComandoRespuesta<Long> ejecutar(ComandoTransaccion comando) {
        Transaccion transaccion = fabricaTransaccion.crear(comando.getId(), comando.getIdFondo());
        return new ComandoRespuesta<>(servicioCancelarSuscripcion.ejecutar(transaccion));
    }
}
