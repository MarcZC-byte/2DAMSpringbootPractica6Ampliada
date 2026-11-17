package com.marczc.practica6ampliada.test;

import com.marczc.practica6ampliada.model.Vehiculo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class TestVehiculo {
    private static final Logger myLog = LoggerFactory.getLogger(TestVehiculo.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void ejecutar() {
        myLog.info("INICIANDO TEST VEHICULO");
        //Insert
        Vehiculo m = new Vehiculo("4561JJJ", "Seat", "Ibiza", 2018, 85000);
        myLog.info(m.toString());
        entityManager.persist(m);

        //Select
        Vehiculo vEncontrado = entityManager.find(Vehiculo.class, m.getId());
        myLog.info(vEncontrado.toString());

        //Update

        vEncontrado.setModelo("Aroa");
        entityManager.flush();

        myLog.info("Nombe cambiado: " + vEncontrado.toString());

        //Delete
        myLog.info("Borrando usuario: ");
        entityManager.remove(vEncontrado);
        myLog.info("Alumno eliminado");
    }
}
