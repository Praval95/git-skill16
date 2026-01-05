package com.mineops.main;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.mineops.entity.Equipment;
import com.mineops.entity.MineSite;
import com.mineops.util.HibernateUtil;

public class UC4_TransferEquipment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("----- TRANSFER EQUIPMENT -----");

        System.out.print("Enter Equipment ID: ");
        int equipmentId = sc.nextInt();

        System.out.print("Enter New Mine ID: ");
        int newMineId = sc.nextInt();
        sc.nextLine();

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Equipment eq = session.get(Equipment.class, equipmentId);
        MineSite mine = session.get(MineSite.class, newMineId);

        if (eq == null) {
            System.out.println("❌ Equipment not found!");
        } else if (mine == null) {
            System.out.println("❌ New Mine ID does not exist!");
        } else {
            eq.setMineId(newMineId);
            session.update(eq);
            tx.commit();
            System.out.println("✅ Equipment transferred successfully!");
        }

        session.close();
        sc.close();
    }
}
