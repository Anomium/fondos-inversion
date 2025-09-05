package com.example.fondos.aplicacion.manejador;

import com.example.fondos.dominio.entidad.transaccion.Transaccion;
import com.example.fondos.infraestructura.transaccion.adaptador.repositorio.RepositorioTransaccion;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ManejadorListarTransacciones {

    private final RepositorioTransaccion repositorioTransaccion;

    public ManejadorListarTransacciones(RepositorioTransaccion repositorioTransaccion) {
        this.repositorioTransaccion = repositorioTransaccion;
    }


    public List<Transaccion> ejecutar() {
        return this.repositorioTransaccion.listar();
    }
}
