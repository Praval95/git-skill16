package com.mineops.main;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.mineops.util.HibernateUtil;
import com.mineops.entity.MineSite;

public class UC2_UpdateMineStatus {
    public static void main(String[] args) {

    	Scanner sc = new Scanner(System.in);

        System.out.println("===== UPDATE MINE STATUS =====");
        System.out.print("Enter Mine ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter New Status (ACTIVE/INACTIVE): ");
        String status = sc.nextLine();

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        MineSite m = session.get(MineSite.class, id);

        if(m == null) {
            System.out.println("❌ Mine ID not found.");
        } else {
            m.setStatus(status);
            session.update(m);
            tx.commit();
            System.out.println("✅ Status Updated Successfully.");
        }

        session.close();
        sc.close();
    }
}
