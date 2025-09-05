package com.example.fondos.dominio.puerto.repositorio;

import com.example.fondos.dominio.entidad.transaccion.Transaccion;

import java.util.List;
import java.util.Optional;

public interface RepositorioSuscripcion {

    Long crear(Transaccion transaccion);
    List<Transaccion> listar();
    Optional<Transaccion> buscarPorId(String id);

}
