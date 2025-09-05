package com.example.fondos.dominio.entidad.fondo;

public enum Fondos {

    FPV_BTG_PACTUAL_RECAUDADORA("1","FPV-BTG-PACTUAL-RECAUDADORA",75000,"FPV"),
    FPV_BTG_PACTUAL_ECOPETROL("2","FPV_BTG_PACTUAL_ECOPETROL",125000,"FPV"),
    DEUDAPRIVADA("3","DEUDAPRIVADA",50000,"FIC"),
    FDO_ACCIONES("4","FDO_ACCIONES",250000,"FIC"),
    FPV_BTG_PACTUAL_DINAMICA("5","FPV_BTG_PACTUAL_DINAMICA",100000,"FPV");

    private final String id;
    private final String nombre;
    private final double montoMinimo;
    private final String categoria;

    Fondos(String id, String nombre, double montoMinimo, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.montoMinimo = montoMinimo;
        this.categoria = categoria;
    }

    public static Fondos buscarPorId(String id) {
        for (Fondos fondo : values()) {
            if (fondo.getId().equals(id)) {
                return fondo;
            }
        }
        return null;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getMontoMinimo() {
        return montoMinimo;
    }

    public String getCategoria() {
        return categoria;
    }
}
