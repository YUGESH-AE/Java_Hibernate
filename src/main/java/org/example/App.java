package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        try {

            Configuration configuration = new Configuration();
            configuration.configure("hibernate.cfg.xml");
            configuration.addAnnotatedClass(Song.class);

            SessionFactory factory = configuration.buildSessionFactory();

            //initialize
            Session session = factory.openSession();
            Song song1 = new Song();
            song1.setSongId(2);
            song1.setSongName("hare");
            song1.setSinger("yugesh ");

            session.beginTransaction();
            session.persist(song1);
            session.getTransaction().commit();
            session.close();

            System.out.println("saved");
        } catch (Exception e) {

            System.out.println(e.getMessage());
        }


    }
}
