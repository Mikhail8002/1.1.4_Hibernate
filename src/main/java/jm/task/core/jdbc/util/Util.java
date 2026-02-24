package jm.task.core.jdbc.util;

import jm.task.core.jdbc.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class Util {
      public static SessionFactory getConnection() {


        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(User.class)
                .buildSessionFactory();

            Session session = sessionFactory.getCurrentSession();
            session.beginTransaction();
            session.getTransaction().commit();



        return sessionFactory;

    }
}
