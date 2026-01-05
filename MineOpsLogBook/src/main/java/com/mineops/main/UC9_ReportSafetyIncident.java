package com.mineops.main;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.mineops.entity.*;
import com.mineops.util.HibernateUtil;

public class UC9_ReportSafetyIncident {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("===== REPORT SAFETY INCIDENT =====");

        System.out.print("Enter Incident ID: ");
        int incidentId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Mine ID: ");
        int mineId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Incident Date (YYYY-MM-DD): ");
        Date date = null;
        try {
            date = new SimpleDateFormat("yyyy-MM-dd").parse(sc.nextLine());
        } catch (Exception e) {
            System.out.println("❌ Invalid date format!");
            return;
        }

        System.out.print("Enter Incident Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Severity (1 to 5): ");
        int severity = Integer.parseInt(sc.nextLine());
        if (severity < 1 || severity > 5) {
            System.out.println("❌ Severity must be between 1 and 5!");
            return;
        }

        System.out.print("Enter Cost of Damage: ");
        double cost = Double.parseDouble(sc.nextLine());

        System.out.print("Enter Equipment ID (optional, press ENTER to skip): ");
        String eInput = sc.nextLine();
        Integer equipmentId = eInput.isEmpty() ? null : Integer.parseInt(eInput);

        System.out.print("Enter Worker ID (optional, press ENTER to skip): ");
        String wInput = sc.nextLine();
        Integer workerId = wInput.isEmpty() ? null : Integer.parseInt(wInput);

        // ----- Hibernate Validation -----
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Mine check
        if (session.get(MineSite.class, mineId) == null) {
            System.out.println("❌ Mine ID does not exist!");
            session.close();
            return;
        }

        // Equipment check
        if (equipmentId != null && session.get(Equipment.class, equipmentId) == null) {
            System.out.println("❌ Invalid Equipment ID!");
            session.close();
            return;
        }

        // Worker check
        if (workerId != null && session.get(Worker.class, workerId) == null) {
            System.out.println("❌ Invalid Worker ID!");
            session.close();
            return;
        }

        // ---- Save Record ----
        SafetyIncident si = new SafetyIncident();
        si.setIncidentId(incidentId);
        si.setMineId(mineId);
        si.setIncidentDate(date);
        si.setType(type);
        si.setSeverity(severity);
        si.setCost(cost);
        si.setEquipmentId(equipmentId);
        si.setWorkerId(workerId);
        si.setStatus("OPEN");

        session.save(si);
        tx.commit();
        session.close();

        System.out.println("✅ Incident Reported Successfully!");
    }
}
