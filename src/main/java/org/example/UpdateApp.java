package org.example;

import org.example.entity.Song;
import org.hibernate.Session;

public class UpdateApp {

    public static void main(String[] args) {
        try {
            Session session = HibernateUtils.getSessionFactory().openSession();

            Song song1 = session.find(Song.class, 2);


            session.beginTransaction();
            song1.setSongName("Drag Me Down");
            song1.setSinger("yugesh");
            session.merge(song1);
            session.getTransaction().commit();
            session.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
