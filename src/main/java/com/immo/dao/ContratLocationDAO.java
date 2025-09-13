package com.immo.dao;

import com.immo.model.ContratLocation;
import com.immo.util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class ContratLocationDAO {

    public List<ContratLocation> findAll() {
        EntityManager em = HibernateUtil.getSessionFactory().createEntityManager();
        try {
            return em.createQuery("SELECT c FROM ContratLocation c", ContratLocation.class).getResultList();
        } finally {
            em.close();
        }
    }

    public ContratLocation findById(Long id) {
        EntityManager em = HibernateUtil.getSessionFactory().createEntityManager();
        try {
            return em.find(ContratLocation.class, id);
        } finally {
            em.close();
        }
    }

    public void save(ContratLocation contrat) {
        EntityManager em = HibernateUtil.getSessionFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(contrat);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void update(ContratLocation contrat) {
        EntityManager em = HibernateUtil.getSessionFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(contrat);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = HibernateUtil.getSessionFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            ContratLocation contrat = em.find(ContratLocation.class, id);
            if (contrat != null) {
                tx.begin();
                em.remove(contrat);
                tx.commit();
            }
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}