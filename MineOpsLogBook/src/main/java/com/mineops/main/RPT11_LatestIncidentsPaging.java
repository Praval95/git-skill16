package com.mineops.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.mineops.entity.SafetyIncident;
import com.mineops.util.HibernateUtil;

public class RPT11_LatestIncidentsPaging {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== RPT11: Latest Incidents With Paging =====");

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();

        System.out.print("Enter Page Number: ");
        int pageNo = sc.nextInt();

        System.out.print("Enter Page Size: ");
        int pageSize = sc.nextInt();

        int firstResult = (pageNo - 1) * pageSize;

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "from SafetyIncident s " +
            "where s.mineId = :mineId " +
            "order by s.incidentDate desc";

        Query<SafetyIncident> query =
                session.createQuery(hql, SafetyIncident.class);
        query.setParameter("mineId", mineId);
        query.setFirstResult(firstResult);
        query.setMaxResults(pageSize);

        List<SafetyIncident> results = query.list();

        System.out.println("\n📄 Incident Page " + pageNo);
        System.out.println("----------------------------------");

        if (results.isEmpty()) {
            System.out.println("❌ No incidents found for this page.");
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
