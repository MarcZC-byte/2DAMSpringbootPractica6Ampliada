package com.marczc.practica6ampliada;

import com.marczc.practica6ampliada.test.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Practica6ampliadaApplication {

    public static void main(String[] args) {
        SpringApplication.run(Practica6ampliadaApplication.class, args);
    }

    @Bean
    public CommandLineRunner run (TestCliente tfrunnerCliente,
                                  TestMecanico tfrunnerMecanico,
                                  TestOrdenReparacion tfrunnerOrdenReparacion,
                                  TestPieza tfrunnerPieza,
                                  TestProveedor tfrunnerProveedor,
                                  TestVehiculo tfrunnerVehiculo
    ){
        return  args -> {
            tfrunnerCliente.ejecutar();
            tfrunnerMecanico.ejecutar();
            tfrunnerOrdenReparacion.ejecutar();
            tfrunnerPieza.ejecutar();
            tfrunnerProveedor.ejecutar();
            tfrunnerVehiculo.ejecutar();
        };
    }
}
