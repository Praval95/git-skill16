package com.mineops.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.mineops.entity.SafetyIncident;
import com.mineops.util.HibernateUtil;

public class RPT6_OpenIncidentsQueue {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== RPT6: Open Incidents Queue =====");

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "from SafetyIncident s " +
            "where s.mineId = :mineId " +
            "and s.status = 'OPEN' " +
            "order by s.incidentDate desc";

        Query<SafetyIncident> query =
                session.createQuery(hql, SafetyIncident.class);
        query.setParameter("mineId", mineId);

        List<SafetyIncident> results = query.list();

        System.out.println("\n🚨 Open Safety Incidents");
        System.out.println("--------------------------------");

        if (results.isEmpty()) {
            System.out.println("✅ No OPEN incidents for this mine.");
        } else {
            for (SafetyIncident s : results) {
                System.out.println(
                    "Incident ID: " + s.getIncidentId() +
                    " | Date: " + s.getIncidentDate() +
                    " | Type: " + s.getType() +
                    " | Severity: " + s.getSeverity() +
                    " | Cost: " + s.getCost() +
                    " | Status: " + s.getStatus()
                );
            }
        }

        session.close();
        sc.close();
    }
}
