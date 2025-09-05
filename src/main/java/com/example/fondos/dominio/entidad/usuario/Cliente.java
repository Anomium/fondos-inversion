package com.example.fondos.dominio.entidad.usuario;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "usuarios")
public class Cliente {

    @Id
    private String id;
    private String nombre;
    private String email;
    private double saldo;
    @Field("preferencia_notificacion")
    private String preferenciaNotificacion;

    public Cliente(String id, String nombre, String email, double saldo, String preferenciaNotificacion) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.saldo = saldo;
        this.preferenciaNotificacion = preferenciaNotificacion;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getPreferenciaNotificacion() {
        return preferenciaNotificacion;
    }

    public void setPreferenciaNotificacion(String preferenciaNotificacion) {
        this.preferenciaNotificacion = preferenciaNotificacion;
    }
}
