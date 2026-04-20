package com.lab.jpa.persistence;

import com.lab.jpa.entity.Estudiante;
import jakarta.persistence.*;
import java.util.List;

public class EstudianteDAO {

    private EntityManagerFactory emf;

    public EstudianteDAO() {
        emf = Persistence.createEntityManagerFactory("LabJPA-PU");
    }

    public void guardar(Estudiante e) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(e);
        em.getTransaction().commit();
        em.close();
    }

    public Estudiante buscarPorId(Long id) {
        EntityManager em = emf.createEntityManager();
        Estudiante e = em.find(Estudiante.class, id);
        em.close();
        return e;
    }

    public List<Estudiante> listarTodos() {
        EntityManager em = emf.createEntityManager();
        List<Estudiante> lista = em.createQuery("SELECT e FROM Estudiante e", Estudiante.class)
                                   .getResultList();
        em.close();
        return lista;
    }

    public void actualizar(Estudiante e) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(e);
        em.getTransaction().commit();
        em.close();
    }

    public void eliminar(Long id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Estudiante e = em.find(Estudiante.class, id);
        if (e != null) em.remove(e);
        em.getTransaction().commit();
        em.close();
    }

    public void cerrar() {
        emf.close();
    }
}
