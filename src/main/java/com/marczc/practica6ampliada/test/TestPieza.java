package com.marczc.practica6ampliada.test;

import com.marczc.practica6ampliada.model.Pieza;
import com.marczc.practica6ampliada.model.Vehiculo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class TestPieza {
    private static final Logger myLog = LoggerFactory.getLogger(TestVehiculo.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void ejecutar() {
        myLog.info("INICIANDO TEST PIEZA");
        //Insert
        Pieza p = new Pieza("Filtro de aceite", "MZC122", 12.50, 40, true);
        myLog.info(p.toString());
        entityManager.persist(p);

        //Select
        Pieza pEncontrado = entityManager.find(Pieza.class, p.getId());
        myLog.info(pEncontrado.toString());

        //Update

        pEncontrado.setNombre("Aroa");
        entityManager.flush();

        myLog.info("Nombe cambiado: " + pEncontrado.toString());

        //Delete
        myLog.info("Borrando usuario: ");
        entityManager.remove(pEncontrado);
        myLog.info("Alumno eliminado");
    }
}
