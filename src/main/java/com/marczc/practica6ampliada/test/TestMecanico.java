package com.marczc.practica6ampliada.test;

import com.marczc.practica6ampliada.enums.TipoEspecialidad;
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
public class TestMecanico {
    private static final Logger myLog = LoggerFactory.getLogger(TestOrdenReparacion.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void ejecutar() {
        myLog.info("INICIANDO TEST MECANICO");
        //Insert
        Mecanico m = new Mecanico("Marc", "Zahonero Castro", TipoEspecialidad.NEUMATICOS, LocalDate.now(), 12);
        entityManager.persist(m);

        //Select
        Mecanico mEncontrado = entityManager.find(Mecanico.class, m.getId());
        myLog.info(mEncontrado.toString());

        //Update

        mEncontrado.setNombre("Aroa");
        entityManager.flush();

        myLog.info("Nombe cambiado: " + mEncontrado.toString());

        //Delete
        myLog.info("Borrando usuario: ");
        entityManager.remove(mEncontrado);
        myLog.info("Alumno eliminado");
    }
}
