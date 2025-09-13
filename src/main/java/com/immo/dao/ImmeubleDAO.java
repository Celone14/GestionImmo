package com.immo.dao;

import com.immo.model.Immeuble;
import com.immo.util.HibernateUtil;
import com.immo.model.Proprietaire;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ImmeubleDAO extends GenericDAOImpl<Immeuble, Long> {

    public List<Immeuble> findByProprietaire(Proprietaire proprietaire) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<Immeuble> query = session.createQuery(
                    "from Immeuble where proprietaire = :proprietaire", Immeuble.class);
            query.setParameter("proprietaire", proprietaire);
            List<Immeuble> immeubles = query.getResultList();
            transaction.commit();
            return immeubles;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Immeuble> findByVille(String ville) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<Immeuble> query = session.createQuery(
                    "from Immeuble where lower(adresse) like lower(:ville)", Immeuble.class);
            query.setParameter("ville", "%" + ville + "%");
            List<Immeuble> immeubles = query.getResultList();
            transaction.commit();
            return immeubles;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Immeuble> findByNom(String nom) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<Immeuble> query = session.createQuery(
                    "from Immeuble where lower(nom) like lower(:nom)", Immeuble.class);
            query.setParameter("nom", "%" + nom + "%");
            List<Immeuble> immeubles = query.getResultList();
            transaction.commit();
            return immeubles;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Immeuble> findWithUnitesDisponibles() {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<Immeuble> query = session.createQuery(
                    "select distinct i from Immeuble i join i.unitesLocation u where u.estDisponible = true",
                    Immeuble.class);
            List<Immeuble> immeubles = query.getResultList();
            transaction.commit();
            return immeubles;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }

    public long countByProprietaire(Proprietaire proprietaire) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<Long> query = session.createQuery(
                    "select count(*) from Immeuble where proprietaire = :proprietaire", Long.class);
            query.setParameter("proprietaire", proprietaire);
            Long count = query.uniqueResult();
            transaction.commit();
            return count != null ? count : 0;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return 0;
        }
    }
}