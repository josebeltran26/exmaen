/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Util.UtilJPA;
import entity.SuperHeroJPA;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaQuery;
import java.util.List;
import static java.util.random.RandomGeneratorFactory.all;

/**
 *
 * @author Josel
 */
public class SuperDAO implements ISuperDAO {

    @Override
    public void insertar(SuperHeroJPA super1) {
        EntityManager em = UtilJPA.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(super1);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public void actualizar(SuperHeroJPA super1) {
        EntityManager em = UtilJPA.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(em);
        } catch (Exception e) {
            em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }

    @Override
    public void eliminar(long id) {
        EntityManager em = UtilJPA.getEntityManager();
        try {
            em.getTransaction().begin();
            SuperHeroJPA superHeroJPA = em.find(SuperHeroJPA.class, id);
            if (superHeroJPA != null) {
                em.remove(superHeroJPA);
            }
            em.getTransaction().commit();

        } catch (Exception e) {
            if(em.getTransaction().isActive()){
            em.getTransaction().rollback();
        } 
        throw e;
        }
        finally {
            em.close();
        }
    }

    @Override
    public SuperHeroJPA buscar(long id) {
        EntityManager em = UtilJPA.getEntityManager();
        try {
            return em.find(SuperHeroJPA.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<SuperHeroJPA> listar() {
        EntityManager em = UtilJPA.getEntityManager();
        try {
            return em.createQuery("SELECT s FROM SuperHeroJPA s", SuperHeroJPA.class).getResultList();
        } finally {
            em.close();
        }
    }
}
