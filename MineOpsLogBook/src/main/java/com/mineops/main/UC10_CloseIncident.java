package com.mineops.main;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.mineops.entity.SafetyIncident;
import com.mineops.util.HibernateUtil;

public class UC10_CloseIncident {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== CLOSE SAFETY INCIDENT =====");
        System.out.print("Enter Incident ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        SafetyIncident incident = session.get(SafetyIncident.class, id);

        if (incident == null) {
            System.out.println("❌ Incident not found!");
            session.close();
            return;
        }

        if (incident.getStatus().equalsIgnoreCase("CLOSED")) {
            System.out.println("⚠ Incident is already CLOSED.");
            session.close();
            return;
        }

        incident.setStatus("CLOSED");
        session.update(incident);
        tx.commit();
        session.close();

        System.out.println("✅ Incident Closed Successfully!");
    }
}
