package com.mineops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.mineops.entity.Equipment;
import com.mineops.util.HibernateUtil;

public class EquipmentDAO {

    public void registerEquipment(Equipment e) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(e);
            tx.commit();
            System.out.println("Equipment Registered Successfully!");
        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            ex.printStackTrace();
        }
    }
}
