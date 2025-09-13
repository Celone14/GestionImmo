package com.immo.dao;

import com.immo.model.Utilisateur;
import com.immo.util.HibernateUtil;
import com.immo.model.RoleUtilisateur;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class UtilisateurDAO extends GenericDAOImpl<Utilisateur, Long> {

    public Optional<Utilisateur> findByEmail(String email) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<Utilisateur> query = session.createQuery(
                    "from Utilisateur where email = :email", Utilisateur.class);
            query.setParameter("email", email);
            Utilisateur utilisateur = query.uniqueResult();
            transaction.commit();
            return Optional.ofNullable(utilisateur);
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return Optional.empty();
        }
    }

    public List<Utilisateur> findByRole(RoleUtilisateur role) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<Utilisateur> query = session.createQuery(
                    "from Utilisateur where role = :role order by nomComplet", Utilisateur.class);
            query.setParameter("role", role);
            List<Utilisateur> utilisateurs = query.getResultList();
            transaction.commit();
            return utilisateurs;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Utilisateur> findByNom(String nom) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<Utilisateur> query = session.createQuery(
                    "from Utilisateur where lower(nomComplet) like lower(:nom) order by nomComplet",
                    Utilisateur.class);
            query.setParameter("nom", "%" + nom + "%");
            List<Utilisateur> utilisateurs = query.getResultList();
            transaction.commit();
            return utilisateurs;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }

    public boolean emailExists(String email) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<Long> query = session.createQuery(
                    "select count(*) from Utilisateur where email = :email", Long.class);
            query.setParameter("email", email);
            Long count = query.uniqueResult();
            transaction.commit();
            return count != null && count > 0;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }

    public boolean emailExistsForOtherUser(String email, Long userId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<Long> query = session.createQuery(
                    "select count(*) from Utilisateur where email = :email and id != :userId", Long.class);
            query.setParameter("email", email);
            query.setParameter("userId", userId);
            Long count = query.uniqueResult();
            transaction.commit();
            return count != null && count > 0;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }

    public long countByRole(RoleUtilisateur role) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<Long> query = session.createQuery(
                    "select count(*) from Utilisateur where role = :role", Long.class);
            query.setParameter("role", role);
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

    public List<Utilisateur> findRecentlyCreated(int limit) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<Utilisateur> query = session.createQuery(
                    "from Utilisateur order by dateCreation desc", Utilisateur.class);
            query.setMaxResults(limit);
            List<Utilisateur> utilisateurs = query.getResultList();
            transaction.commit();
            return utilisateurs;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }

    public int updatePassword(Long userId, String newPassword) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<?> query = session.createQuery(
                    "update Utilisateur set motDePasse = :newPassword where id = :userId");
            query.setParameter("newPassword", newPassword);
            query.setParameter("userId", userId);
            int result = query.executeUpdate();
            transaction.commit();
            return result;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return 0;
        }
    }
}