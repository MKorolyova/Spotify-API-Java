package org.example.HibernateORM.dao;

import org.example.HibernateORM.HibernateORM;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AbstractDAO<T> {

    private Class<T> clazz;

    public final void setClazz(final Class<T> clazzToSet) {
        clazz = clazzToSet;
    }

    public void create(final T entity){
        Session session = null;
        Transaction transaction = null;
        try {
            session = HibernateORM.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.save(entity);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null && transaction.getStatus().canRollback()) transaction.rollback();
            throw e;
        } finally {
            if (session != null) session.close();
        }
    }

    public void update(final T entity) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = HibernateORM.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.merge(entity);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null && transaction.getStatus().canRollback()) transaction.rollback();
            throw e;
        } finally {
            if (session != null) session.close();
        }
    }

    public void delete(final T entity) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = HibernateORM.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.delete(entity);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null && transaction.getStatus().canRollback()) transaction.rollback();
            throw e;
        } finally {
            if (session != null) session.close();
        }
    }

    public T findOneById(final Long id) {
        try (Session session = HibernateORM.getSessionFactory().openSession()) {
            return session.get(clazz, id);
        } catch (Exception e) {
            throw e;
        }
    }

}
