package com.example.fondos.dominio.servicio;

import com.example.fondos.dominio.entidad.fondo.Fondo;
import com.example.fondos.dominio.entidad.transaccion.Transaccion;
import com.example.fondos.dominio.entidad.usuario.Cliente;
import com.example.fondos.dominio.puerto.repositorio.RepositorioSuscripcion;

public class ServicioCancelarSuscripcion {

    private final RepositorioSuscripcion repositorioSuscripcion;

    public ServicioCancelarSuscripcion(RepositorioSuscripcion repositorioSuscripcion) {
        this.repositorioSuscripcion = repositorioSuscripcion;
    }

    public Long ejecutar(Transaccion transaccion) {
        this.repositorioSuscripcion.buscarPorId(transaccion.getId())
                .ifPresent(transaccion1 -> {
                    transaccion1.getFondo().stream()
                            .filter(fondo -> fondo.getId().equals(transaccion.getIdFondo()))
                            .forEach(fondo -> {
                                fondo.setEstado("SUSPENDIDO");
                                devolucionSaldo(transaccion1.getCliente(), fondo);
                            });

                    this.repositorioSuscripcion.crear(transaccion1);
                });
        
        return 1L;
    }

    public void devolucionSaldo(Cliente cliente, Fondo fondo) {

        double montoARetirar = fondo.getMonto();

        if (montoARetirar > 0) {
            fondo.setMonto(0.0);
            cliente.setSaldo(cliente.getSaldo() + montoARetirar);
        }

    }


}
