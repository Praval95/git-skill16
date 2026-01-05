package com.mineops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.mineops.entity.ProductionLog;
import com.mineops.util.HibernateUtil;

public class ProductionLogDAO {

    public void saveProduction(ProductionLog p) {
        Transaction tx = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(p);
            tx.commit();
            System.out.println("✔ Production Log Recorded Successfully!");
        } catch(Exception e) {
            if(tx != null) tx.rollback();
            System.out.println("❌ Failed to save production log!");
            e.printStackTrace();
        }
    }
}
