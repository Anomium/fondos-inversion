package com.example.fondos.aplicacion.manejador;

import com.example.fondos.aplicacion.ComandoTransaccion;
import com.example.fondos.aplicacion.fabrica.FabricaTransaccion;
import com.example.fondos.comun.ComandoRespuesta;
import com.example.fondos.comun.manejador.ManejadorComandoRespuesta;
import com.example.fondos.dominio.entidad.transaccion.Transaccion;
import com.example.fondos.dominio.servicio.ServicioCrearSuscripcion;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ManejadorCrearTransaccion implements ManejadorComandoRespuesta<ComandoTransaccion, ComandoRespuesta<Long>> {

    private final FabricaTransaccion fabricaTransaccion;
    private final ServicioCrearSuscripcion servicioCrearSuscripcion;

    public ManejadorCrearTransaccion(FabricaTransaccion fabricaTransaccion, ServicioCrearSuscripcion servicioCrearSuscripcion) {
        this.fabricaTransaccion = fabricaTransaccion;
        this.servicioCrearSuscripcion = servicioCrearSuscripcion;
    }

    @Override
    public ComandoRespuesta<Long> ejecutar(ComandoTransaccion comando) {
        Transaccion transaccion = fabricaTransaccion.crear(comando);
        transaccion.setId(UUID.randomUUID().toString());
        return new ComandoRespuesta<>(this.servicioCrearSuscripcion.ejecutar(transaccion));
    }
}
