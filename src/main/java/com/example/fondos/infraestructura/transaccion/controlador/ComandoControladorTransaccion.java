package com.example.fondos.infraestructura.transaccion.controlador;

import com.example.fondos.aplicacion.ComandoTransaccion;
import com.example.fondos.aplicacion.manejador.ManejadorCancelarSuscripcion;
import com.example.fondos.aplicacion.manejador.ManejadorCrearTransaccion;
import com.example.fondos.comun.ComandoRespuesta;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transaccion")
public class ComandoControladorTransaccion {

    private final ManejadorCrearTransaccion manejadorCrearTransaccion;
    private final ManejadorCancelarSuscripcion manejadorCancelarSuscripcion;

    public ComandoControladorTransaccion(ManejadorCrearTransaccion manejadorCrearTransaccion, ManejadorCancelarSuscripcion manejadorCancelarSuscripcion) {
        this.manejadorCrearTransaccion = manejadorCrearTransaccion;
        this.manejadorCancelarSuscripcion = manejadorCancelarSuscripcion;
    }

    @PostMapping("/crear")
    public ComandoRespuesta<Long> crear(@RequestBody ComandoTransaccion comandoTransaccion) {
        return manejadorCrearTransaccion.ejecutar(comandoTransaccion);
    }

    @PostMapping("/cancelar/suscripcion")
    public ComandoRespuesta<Long> cancelarSuscripcion(@RequestBody ComandoTransaccion comandoTransaccion) {
        return manejadorCancelarSuscripcion.ejecutar(comandoTransaccion);
    }


}
