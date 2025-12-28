package org.example;

import org.example.entity.Song;
import org.hibernate.Session;

public class ReadApp {

    public static void main(String[] args) {

        try {

            Session session = HibernateUtils.getSessionFactory().openSession();

            session.beginTransaction();
            Song song = session.find(Song.class, 1);
            session.getTransaction().commit();
            System.out.println(song);

            session.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
