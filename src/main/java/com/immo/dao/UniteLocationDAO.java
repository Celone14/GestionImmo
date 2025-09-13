package com.immo.dao;

import com.immo.model.UniteLocation;
import com.immo.model.Immeuble;
import com.immo.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.math.BigDecimal;
import java.util.List;

public class UniteLocationDAO extends GenericDAOImpl<UniteLocation, Long> {

    public List<UniteLocation> findByImmeuble(Immeuble immeuble) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<UniteLocation> query = session.createQuery(
                    "from UniteLocation where immeuble = :immeuble order by numeroUnite",
                    UniteLocation.class);
            query.setParameter("immeuble", immeuble);
            List<UniteLocation> unites = query.getResultList();
            transaction.commit();
            return unites;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }

    public List<UniteLocation> findDisponibles() {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<UniteLocation> query = session.createQuery(
                    "from UniteLocation where estDisponible = true order by loyerMensuel",
                    UniteLocation.class);
            List<UniteLocation> unites = query.getResultList();
            transaction.commit();
            return unites;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }

    public List<UniteLocation> findByPrixMax(BigDecimal prixMax) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<UniteLocation> query = session.createQuery(
                    "from UniteLocation where loyerMensuel <= :prixMax and estDisponible = true order by loyerMensuel",
                    UniteLocation.class);
            query.setParameter("prixMax", prixMax);
            List<UniteLocation> unites = query.getResultList();
            transaction.commit();
            return unites;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }

    public List<UniteLocation> findByNombrePieces(int nombrePieces) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<UniteLocation> query = session.createQuery(
                    "from UniteLocation where nombrePieces = :nombrePieces and estDisponible = true order by loyerMensuel",
                    UniteLocation.class);
            query.setParameter("nombrePieces", nombrePieces);
            List<UniteLocation> unites = query.getResultList();
            transaction.commit();
            return unites;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }

    public List<UniteLocation> findBySuperficieMin(BigDecimal superficieMin) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<UniteLocation> query = session.createQuery(
                    "from UniteLocation where superficie >= :superficieMin and estDisponible = true order by superficie",
                    UniteLocation.class);
            query.setParameter("superficieMin", superficieMin);
            List<UniteLocation> unites = query.getResultList();
            transaction.commit();
            return unites;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }

    public List<UniteLocation> searchAdvanced(BigDecimal prixMin, BigDecimal prixMax,
                                              Integer piecesMin, Integer piecesMax,
                                              BigDecimal superficieMin, String ville) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            StringBuilder hql = new StringBuilder(
                    "select u from UniteLocation u join u.immeuble i where u.estDisponible = true");

            if (prixMin != null) {
                hql.append(" and u.loyerMensuel >= :prixMin");
            }
            if (prixMax != null) {
                hql.append(" and u.loyerMensuel <= :prixMax");
            }
            if (piecesMin != null) {
                hql.append(" and u.nombrePieces >= :piecesMin");
            }
            if (piecesMax != null) {
                hql.append(" and u.nombrePieces <= :piecesMax");
            }
            if (superficieMin != null) {
                hql.append(" and u.superficie >= :superficieMin");
            }
            if (ville != null && !ville.trim().isEmpty()) {
                hql.append(" and lower(i.adresse) like lower(:ville)");
            }

            hql.append(" order by u.loyerMensuel");

            Query<UniteLocation> query = session.createQuery(hql.toString(), UniteLocation.class);

            if (prixMin != null) {
                query.setParameter("prixMin", prixMin);
            }
            if (prixMax != null) {
                query.setParameter("prixMax", prixMax);
            }
            if (piecesMin != null) {
                query.setParameter("piecesMin", piecesMin);
            }
            if (piecesMax != null) {
                query.setParameter("piecesMax", piecesMax);
            }
            if (superficieMin != null) {
                query.setParameter("superficieMin", superficieMin);
            }
            if (ville != null && !ville.trim().isEmpty()) {
                query.setParameter("ville", "%" + ville + "%");
            }

            List<UniteLocation> unites = query.getResultList();
            transaction.commit();
            return unites;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }

    public long countUnitesDisponiblesByImmeuble(Immeuble immeuble) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<Long> query = session.createQuery(
                    "select count(*) from UniteLocation where immeuble = :immeuble and estDisponible = true",
                    Long.class);
            query.setParameter("immeuble", immeuble);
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