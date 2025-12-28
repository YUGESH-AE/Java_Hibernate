package org.example;

import org.example.entity.Song;
import org.hibernate.Session;

public class DeleteApp {
    public static void main(String[] args) {
        try {
            Session session = HibernateUtils.getSessionFactory().openSession();

            Song song = session.find(Song.class, 2);
            session.beginTransaction();
            session.remove(song);
            session.getTransaction().commit();
        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}
