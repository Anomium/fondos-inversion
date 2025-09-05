package com.example.fondos.infraestructura.transaccion.adaptador.repositorio;

import com.example.fondos.dominio.entidad.transaccion.Transaccion;
import com.example.fondos.dominio.puerto.repositorio.RepositorioSuscripcion;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class RepositorioTransaccion implements RepositorioSuscripcion {

    private final TransaccionMongoRepository transaccionMongoRepository;

    public RepositorioTransaccion(TransaccionMongoRepository transaccionMongoRepository) {
        this.transaccionMongoRepository = transaccionMongoRepository;
    }

    @Override
    public Long crear(Transaccion transaccion) {
        transaccionMongoRepository.save(transaccion);
        return 1L;
    }

    @Override
    public List<Transaccion> listar() {
        return transaccionMongoRepository.findAll();
    }

    @Override
    public Optional<Transaccion> buscarPorId(String id) {
        return transaccionMongoRepository.findById(id);
    }
}
