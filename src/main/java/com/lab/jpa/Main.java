package com.lab.jpa;

import com.lab.jpa.entity.Estudiante;
import com.lab.jpa.persistence.EstudianteDAO;
import java.util.List;

/**
 * Clase principal - punto de entrada del laboratorio
 */
public class Main {

    public static void main(String[] args) {
        EstudianteDAO dao = new EstudianteDAO();

        // CREATE
        System.out.println("=== Creando estudiantes ===");
        Estudiante e1 = new Estudiante("Ana García", "20230001", "Ingeniería en Sistemas");
        Estudiante e2 = new Estudiante("Carlos López", "20230002", "Ciencias de la Computación");
        dao.guardar(e1);
        dao.guardar(e2);
        System.out.println("Guardados: " + e1 + ", " + e2);

        // READ - Listar todos
        System.out.println("\n=== Listando todos ===");
        List<Estudiante> todos = dao.listarTodos();
        todos.forEach(System.out::println);

        // UPDATE
        System.out.println("\n=== Actualizando ===");
        e1.setCarrera("Ingeniería Informática");
        dao.actualizar(e1);
        System.out.println("Actualizado: " + dao.buscarPorId(e1.getId()));

        // DELETE
        System.out.println("\n=== Eliminando ===");
        dao.eliminar(e2.getId());
        System.out.println("Eliminado estudiante con ID: " + e2.getId());
        System.out.println("Lista final:");
        dao.listarTodos().forEach(System.out::println);

        dao.cerrar();
    }
}
