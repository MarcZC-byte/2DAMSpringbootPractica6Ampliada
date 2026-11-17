package com.marczc.practica6ampliada.test;

import com.marczc.practica6ampliada.enums.TipoEstado;
import com.marczc.practica6ampliada.model.OrdenReparacion;
import com.marczc.practica6ampliada.model.Vehiculo;
import com.marczc.practica6ampliada.model.Mecanico;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class TestOrdenReparacion {
    private static final Logger myLog = LoggerFactory.getLogger(TestOrdenReparacion.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void ejecutar() {
        myLog.info("INICIANDO TEST ORDEN REPARACION");
        //Insert
        OrdenReparacion o = new OrdenReparacion("Cambio de aceite y gas", LocalDate.now(), TipoEstado.FINALIZADA, 67.99);
        entityManager.persist(o);

        //Select
        OrdenReparacion oEncontrado = entityManager.find(OrdenReparacion.class, o.getId());
        myLog.info(oEncontrado.toString());

        //Update

        oEncontrado.setDescripcion("Aroa");
        entityManager.flush();

        myLog.info("Nombe cambiado: " + oEncontrado.toString());

        //Delete
        myLog.info("Borrando usuario: ");
        entityManager.remove(oEncontrado);
        myLog.info("Alumno eliminado");
    }
}
