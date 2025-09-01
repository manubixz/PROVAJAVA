package edu.ifba;

import edu.ifba.model.Estadio;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
      Estadio estadio = new Estadio();

		EntityManagerFactory factory = Persistence.createEntityManagerFactory("mysql");
		EntityManager em = factory.createEntityManager();
		em.getTransaction().begin();
		em.persist(estadio);
		em.getTransaction().commit();
		em.close();

		System.out.println("Salvo com sucesso!");

        System.out.println("Salvo com sucesso!");
    }
}