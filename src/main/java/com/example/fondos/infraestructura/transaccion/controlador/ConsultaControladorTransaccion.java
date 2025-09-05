package com.example.fondos.infraestructura.transaccion.controlador;

import com.example.fondos.aplicacion.manejador.ManejadorListarTransacciones;
import com.example.fondos.dominio.entidad.transaccion.Transaccion;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/transaccion")
public class ConsultaControladorTransaccion {

    private final ManejadorListarTransacciones manejadorListarTransacciones;

    public ConsultaControladorTransaccion(ManejadorListarTransacciones manejadorListarTransacciones) {
        this.manejadorListarTransacciones = manejadorListarTransacciones;

    }

    @GetMapping
    public List<Transaccion> listar() {
        return manejadorListarTransacciones.ejecutar();
    }

}
