package com.marczc.practica6ampliada.test;

import com.marczc.practica6ampliada.model.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class TestCliente {
    private static final Logger myLog = LoggerFactory.getLogger(TestCliente.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void ejecutar() {
        myLog.info("INICIANDO TEST CLIENTE");
        //Insert
        Cliente c = new Cliente("Marc", "Zahonero Corbalan", "22622222B", "622242222", "marc.zah@gmail.com");
        myLog.info(c.toString());
        entityManager.persist(c);

        //Select
        Cliente cEncontrado = entityManager.find(Cliente.class, c.getId());
        myLog.info(cEncontrado.toString());

        //Update

        cEncontrado.setNombre("Aroa");
        entityManager.flush();

        myLog.info("Nombe cambiado: " + cEncontrado.toString());

        //Delete
        myLog.info("Borrando usuario: ");
        entityManager.remove(cEncontrado);
        myLog.info("Alumno eliminado");
    }
}
