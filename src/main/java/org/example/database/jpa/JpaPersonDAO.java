package org.example.database.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.io.InputStream;
import java.util.List;
import java.util.Properties;


//In each of the methods (save,delete ...) I also created a transaction
//In the real world project I would do this inside the Service layer
public class JpaPersonDAO implements PersonDAO{
    private EntityManagerFactory emf;

    public JpaPersonDAO() {
        try {
            // Load application.properties from resources
            Properties props = new Properties();
            try (InputStream input = Thread.currentThread()
                    .getContextClassLoader()
                    .getResourceAsStream("application.properties")) {
                if (input == null) {
                    throw new RuntimeException("application.properties not found in resources");
                }
                props.load(input);
            }

            // Pass properties when creating EntityManagerFactory
            emf = Persistence.createEntityManagerFactory("my-pu", props);

        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize JPA", e);
        }
    }

    @Override
    public List<Person> findAll() {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        List<Person> people = em.createQuery("select p from Person p", Person.class).getResultList();
        em.getTransaction().commit();
        em.close();
        return people;
    }

    @Override
    public Person findById(Integer id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Person person = em.find(Person.class, id);
        em.getTransaction().commit();
        em.close();
        return person;
    }

    @Override
    public Integer save(Person p) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(p);
        em.getTransaction().commit();
        em.close();
        return p.getId();
    }

    @Override
    public void delete(Person p) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.remove(em.find(Person.class, p.getId()));
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public List<Integer> getIds() {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        List<Integer> ids = em.createQuery("select p.id from Person p", Integer.class)
                .getResultList();
        return ids;
    }
}
