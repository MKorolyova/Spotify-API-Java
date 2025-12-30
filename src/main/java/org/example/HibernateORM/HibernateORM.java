package org.example.HibernateORM;
import org.example.HibernateORM.entity.LikedSong;
import org.example.HibernateORM.entity.Review;
import org.example.HibernateORM.entity.User;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * @author Maryna Korolova
 *
 */
public class HibernateORM {
    private static final SessionFactory sessionFactory = buildSessionFactory();


    private static SessionFactory buildSessionFactory()
    {
        try {
            return new Configuration()
                    .configure()
                    .addAnnotatedClass(User.class)
                    .addAnnotatedClass(Review.class)
                    .addAnnotatedClass(LikedSong.class)
                    .buildSessionFactory();
        }
        catch (Throwable ex) {
            System.err.println("SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    /**
     * Returns the globally shared Hibernate {@link SessionFactory}.
     *
     * @return the singleton SessionFactory instance
     */
    public static SessionFactory getSessionFactory() {return sessionFactory;}
}
