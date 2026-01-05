package com.mineops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.mineops.entity.Worker;
import com.mineops.util.HibernateUtil;

public class WorkerDAO {

    public void saveWorker(Worker w) {
        Transaction tx = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(w);
            tx.commit();
            System.out.println("Worker registered successfully!");
        } catch(Exception e) {
            if(tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
