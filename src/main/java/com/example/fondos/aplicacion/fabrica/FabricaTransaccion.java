package com.example.fondos.aplicacion.fabrica;

import com.example.fondos.aplicacion.ComandoCliente;
import com.example.fondos.aplicacion.ComandoFondo;
import com.example.fondos.aplicacion.ComandoTransaccion;
import com.example.fondos.dominio.entidad.fondo.Fondo;
import com.example.fondos.dominio.entidad.transaccion.Transaccion;
import com.example.fondos.dominio.entidad.usuario.Cliente;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class FabricaTransaccion {

    public Transaccion crear(String id, String idFondo) {
        return new Transaccion(id, idFondo);
    }

    public Transaccion crear(ComandoTransaccion comandoTransaccion) {
        return new Transaccion(
                comandoTransaccion.getIdentificadorUnicoTransaccion(),
                crearCliente(comandoTransaccion.getCliente()),
                crearListaFondos(comandoTransaccion.getFondo())
        );
    }

    private Cliente crearCliente(ComandoCliente comandoCliente) {
        return new Cliente(
                comandoCliente.getId(),
                comandoCliente.getNombre(),
                comandoCliente.getEmail(),
                comandoCliente.getSaldo(),
                comandoCliente.getPreferenciaNotificacion()
        );
    }

    private List<Fondo> crearListaFondos(List<ComandoFondo> comandoFondos) {
        return comandoFondos.stream()
                .map(this::crearFondo)
                .collect(Collectors.toList());
    }

    private Fondo crearFondo(ComandoFondo comandoFondo) {
        return new Fondo(
                comandoFondo.getId(),
                comandoFondo.getMonto()
        );
    }

}
