package com.example.fondos.dominio.entidad.transaccion;

import com.example.fondos.dominio.entidad.fondo.Fondo;
import com.example.fondos.dominio.entidad.usuario.Cliente;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;

@Document(collection = "transacciones")
public class Transaccion {

    @Id
    private String id;
    @Field("identificador_unico_transaccion")
    private String identificadorUnicoTransaccion;
    private Cliente cliente;
    private List<Fondo> fondo;
    private String idFondo;

    public Transaccion(String identificadorUnicoTransaccion, Cliente cliente, List<Fondo> fondo) {
        this.identificadorUnicoTransaccion = identificadorUnicoTransaccion;
        this.cliente = cliente;
        this.fondo = fondo;
    }

    public Transaccion(String id, String identificadorUnicoTransaccion, Cliente cliente, List<Fondo> fondo) {
        this.id = id;
        this.identificadorUnicoTransaccion = identificadorUnicoTransaccion;
        this.cliente = cliente;
        this.fondo = fondo;
    }

    public Transaccion(String id, String idFondo) {
        this.id = id;
        this.idFondo = idFondo;
    }

    public Transaccion() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdentificadorUnicoTransaccion() {
        return identificadorUnicoTransaccion;
    }

    public void setIdentificadorUnicoTransaccion(String identificadorUnicoTransaccion) {
        this.identificadorUnicoTransaccion = identificadorUnicoTransaccion;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<Fondo> getFondo() {
        return fondo;
    }

    public void setFondo(List<Fondo> fondo) {
        this.fondo = fondo;
    }

    public String getIdFondo() {
        return idFondo;
    }

    public void setIdFondo(String idFondo) {
        this.idFondo = idFondo;
    }
}
