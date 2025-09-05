package com.example.fondos.infraestructura.configuracion;

import com.example.fondos.dominio.puerto.repositorio.RepositorioSuscripcion;
import com.example.fondos.dominio.servicio.ServicioCancelarSuscripcion;
import com.example.fondos.dominio.servicio.ServicioCrearSuscripcion;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanServicio {

    @Bean
    public ServicioCrearSuscripcion servicioCrearSuscripcion(RepositorioSuscripcion repositorioSuscripcion) {
        return new ServicioCrearSuscripcion(repositorioSuscripcion);
    }

    @Bean
    public ServicioCancelarSuscripcion servicioCancelarSuscripcion(RepositorioSuscripcion repositorioSuscripcion) {
        return new ServicioCancelarSuscripcion(repositorioSuscripcion);
    }
}
