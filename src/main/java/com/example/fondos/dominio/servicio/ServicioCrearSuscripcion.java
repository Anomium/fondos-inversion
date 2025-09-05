package com.example.fondos.dominio.servicio;


import com.example.fondos.dominio.entidad.fondo.Fondo;
import com.example.fondos.dominio.entidad.fondo.Fondos;
import com.example.fondos.dominio.entidad.transaccion.Transaccion;
import com.example.fondos.dominio.entidad.usuario.Cliente;
import com.example.fondos.dominio.puerto.repositorio.RepositorioSuscripcion;

import java.util.List;

public class ServicioCrearSuscripcion {

    private final RepositorioSuscripcion repositorioSuscripcion;

    public ServicioCrearSuscripcion(RepositorioSuscripcion repositorioSuscripcion) {
        this.repositorioSuscripcion = repositorioSuscripcion;
    }

    public Long ejecutar(Transaccion transaccion) {
        crearListaFondos(transaccion.getFondo(), transaccion);
        return this.repositorioSuscripcion.crear(transaccion);
    }

    private void crearListaFondos(List<Fondo> fondos, Transaccion transaccion) {
        fondos.stream()
                .map(fondo -> crearFondo(fondo, transaccion))
                .toList();
    }

    private Fondo crearFondo(Fondo fondo, Transaccion transaccion) {
        Fondos fondosEstandar = Fondos.buscarPorId(fondo.getId());
        descontarValorMontoMinimo(fondo, transaccion, fondosEstandar);
        fondo.setNombre(fondosEstandar.getNombre());
        fondo.setMonto(fondo.getMonto());
        fondo.setCategoria(fondosEstandar.getCategoria());
        fondo.setEstado("ACTIVO");//SUSPENDIDO

        return fondo;
    }

    private void descontarValorMontoMinimo(Fondo fondo, Transaccion transaccion, Fondos fondosEstandar){
        Cliente cliente = transaccion.getCliente();
        if(fondo.getMonto() > cliente.getSaldo() && fondosEstandar.getMontoMinimo() < fondo.getMonto()){
            throw new RuntimeException(String.format("No tiene saldo disponible para vincularse al fondo %s%n", fondosEstandar.getNombre()));
        }
        transaccion.getCliente().setSaldo(cliente.getSaldo() - fondo.getMonto());
    }
}
