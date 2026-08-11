package com.portal.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public final class JPAUtil {


    private static final EntityManagerFactory ENTITY_MANAGER_FACTORY;


    static {

        try {

            ENTITY_MANAGER_FACTORY =
                    Persistence.createEntityManagerFactory(
                            "portalPU"
                    );

        } catch (Throwable exception) {

            System.err.println(
                    "Failed to initialize EntityManagerFactory"
            );

            throw new ExceptionInInitializerError(
                    exception
            );

        }

    }



    private JPAUtil() {
        // Prevent object creation
    }




    /**
     * Creates a new EntityManager
     *
     * @return EntityManager instance
     */
    public static EntityManager getEntityManager() {

        return ENTITY_MANAGER_FACTORY
                .createEntityManager();

    }





    /**
     * Close EntityManagerFactory
     *
     * Call when application stops
     */
    public static void close() {

        if (ENTITY_MANAGER_FACTORY != null &&
                ENTITY_MANAGER_FACTORY.isOpen()) {

            ENTITY_MANAGER_FACTORY.close();

        }

    }

}