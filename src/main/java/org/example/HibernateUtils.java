package org.example;

import org.example.entity.Song;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtils {

    private static SessionFactory factory;

    public static SessionFactory getSessionFactory() {

        if (factory == null) {
            Configuration configuration = new Configuration();
            configuration.configure("hibernate.cfg.xml");
            configuration.addAnnotatedClass(Song.class);

            //it needs to be singleton as it is heavy
            factory = configuration.buildSessionFactory();
        }
        return factory;
    }
}
