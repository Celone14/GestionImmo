package com.immo.util;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class HibernateUtil {
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            // Create the ServiceRegistry from hibernate.cfg.xml
            StandardServiceRegistry standardRegistry = new StandardServiceRegistryBuilder()
                    .configure("hibernate.cfg.xml")
                    .build();

            // Create MetadataSources
            MetadataSources sources = new MetadataSources(standardRegistry);

            // Add annotated classes
            sources.addAnnotatedClass(com.immo.model.Utilisateur.class);
            sources.addAnnotatedClass(com.immo.model.Proprietaire.class);
            sources.addAnnotatedClass(com.immo.model.Locataire.class);
            sources.addAnnotatedClass(com.immo.model.Immeuble.class);
            sources.addAnnotatedClass(com.immo.model.UniteLocation.class);
            sources.addAnnotatedClass(com.immo.model.ContratLocation.class);
            sources.addAnnotatedClass(com.immo.model.Paiement.class);

            // Create Metadata
            Metadata metadata = sources.getMetadataBuilder().build();

            // Create SessionFactory
            return metadata.getSessionFactoryBuilder().build();
        } catch (Exception e) {
            System.err.println("Initial SessionFactory creation failed: " + e);
            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        getSessionFactory().close();
    }
}