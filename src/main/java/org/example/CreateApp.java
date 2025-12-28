package org.example;

import org.example.entity.Song;
import org.hibernate.Session;

/**
 * Hello world!
 *
 */
public class CreateApp {
    public static void main(String[] args) {
        try {
            //initialize
            Session session = HibernateUtils.getSessionFactory().openSession();
            Song song1 = new Song();
            song1.setSongName("hare");
            song1.setSinger("yugesh ");
            song1.setSongId(5);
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
