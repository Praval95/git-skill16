package com.mineops.main;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.mineops.util.HibernateUtil;

public class RPT12_BulkMaintenanceUpdate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== RPT12: Bulk Maintenance Update =====");

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        String hql =
            "update Equipment e " +
            "set e.status = 'MAINTENANCE' " +
            "where e.mineId = :mineId " +
            "and e.status = 'BROKEN'";

        Query query = session.createQuery(hql);
        query.setParameter("mineId", mineId);

        int updatedRows = query.executeUpdate();

        tx.commit();
        session.close();
        sc.close();

        System.out.println("\n🛠 Bulk Maintenance Update Completed");
        System.out.println("Equipment moved to MAINTENANCE: " + updatedRows);
    }
}
