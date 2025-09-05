package com.example.fondos.infraestructura.transaccion.adaptador.repositorio;

import com.example.fondos.dominio.entidad.transaccion.Transaccion;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TransaccionMongoRepository extends MongoRepository<Transaccion, String> {
}
