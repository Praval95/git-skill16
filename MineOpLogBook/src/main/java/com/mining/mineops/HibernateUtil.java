package com.mining.mineops;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    static {
        try {
            Configuration cfg = new Configuration();
            cfg.configure("hibernate.cfg.xml");

            ServiceRegistry registry =
                    new StandardServiceRegistryBuilder()
                    .applySettings(cfg.getProperties()).build();

            sessionFactory = cfg.buildSessionFactory(registry);

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("❌ Hibernate setup failed");
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
