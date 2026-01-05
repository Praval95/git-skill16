package com.mineops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.mineops.entity.ShiftLog;
import com.mineops.util.HibernateUtil;

public class ShiftLogDAO {

    public void saveShift(ShiftLog s) {
        Transaction tx = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(s);
            tx.commit();
            System.out.println("Shift Log Created Successfully!");
        } catch(Exception e) {
            if(tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
