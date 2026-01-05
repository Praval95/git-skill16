package com.mineops.main;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.mineops.entity.*;
import com.mineops.util.HibernateUtil;

public class UC8_RecordEquipmentUsage {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("===== RECORD EQUIPMENT USAGE =====");

        System.out.print("Enter Usage ID: ");
        int usageId = sc.nextInt();

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();

        System.out.print("Enter Equipment ID: ");
        int equipmentId = sc.nextInt();
        sc.nextLine(); // flush extra line

        System.out.print("Enter Usage Date (YYYY-MM-DD): ");
        String dateInput = sc.nextLine();

        System.out.print("Enter Running Hours: ");
        double runningHours = sc.nextDouble();
        sc.nextLine();

        System.out.print("Breakdown? (Y/N): ");
        String breakdown = sc.nextLine().toUpperCase();

        System.out.print("Enter Downtime Hours: ");
        double downtime = sc.nextDouble();

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // VALIDATION CHECKS
        MineSite mine = session.get(MineSite.class, mineId);
        if (mine == null) {
            System.out.println("❌ Mine ID NOT FOUND!");
            session.close();
            return;
        }

        Equipment eq = session.get(Equipment.class, equipmentId);
        if (eq == null) {
            System.out.println("❌ Equipment ID NOT FOUND!");
            session.close();
            return;
        }

        if (eq.getMineId() != mineId) {
            System.out.println("❌ Equipment does NOT belong to this Mine. Transfer first!");
            session.close();
            return;
        }

        // Save the usage record
        try {
            EquipmentUsage e = new EquipmentUsage();
            e.setUsageId(usageId);
            e.setMineId(mineId);
            e.setEquipmentId(equipmentId);

            Date date = new SimpleDateFormat("yyyy-MM-dd").parse(dateInput);
            e.setUsageDate(date);

            e.setRunningHours(runningHours);
            e.setBreakdown(breakdown);
            e.setDowntimeHours(downtime);

            session.save(e);
            tx.commit();

            System.out.println("\n✅ Equipment Usage Recorded Successfully!");

        } catch (Exception ex) {
            ex.printStackTrace();
            tx.rollback();
            System.out.println("❌ Error! Record not saved.");
        }

        session.close();
        sc.close();
    }
}
