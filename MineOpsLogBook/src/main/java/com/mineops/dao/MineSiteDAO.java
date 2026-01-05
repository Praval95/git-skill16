package com.mineops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.mineops.entity.MineSite;
import com.mineops.util.HibernateUtil;

public class MineSiteDAO {

    public boolean mineExists(int mineId) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        MineSite m = s.get(MineSite.class, mineId);
        s.close();
        return m != null;
    }

    public void registerMineSite(MineSite m) {
        Transaction tx = null;

        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(m);
            tx.commit();
            System.out.println("Mine registered successfully.");
        } catch(Exception e) {
            if(tx != null) tx.rollback();
            System.out.println("Error registering mine: " + e.getMessage());
        }
    }

	public void updateMineStatus(int id, String status) {
		// TODO Auto-generated method stub
		
	}
}
