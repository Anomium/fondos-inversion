package com.example.fondos.aplicacion;

import java.util.List;


public class ComandoTransaccion {

    private String id;
    private String identificadorUnicoTransaccion;
    private ComandoCliente cliente;
    private List<ComandoFondo> fondo;

    private String idFondo;

    public ComandoTransaccion(String id, String identificadorUnicoTransaccion, ComandoCliente cliente, List<ComandoFondo> fondo) {
        this.id = id;
        this.identificadorUnicoTransaccion = identificadorUnicoTransaccion;
        this.cliente = cliente;
        this.fondo = fondo;
    }

    public ComandoTransaccion(String id, String idFondo) {
        this.id = id;
        this.idFondo = idFondo;
    }

    public ComandoTransaccion() {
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

    public ComandoCliente getCliente() {
        return cliente;
    }

    public void setCliente(ComandoCliente cliente) {
        this.cliente = cliente;
    }

    public List<ComandoFondo> getFondo() {
        return fondo;
    }

    public void setFondo(List<ComandoFondo> fondo) {
        this.fondo = fondo;
    }

    public String getIdFondo() {
        return idFondo;
    }

    public void setIdFondo(String idFondo) {
        this.idFondo = idFondo;
    }
}
