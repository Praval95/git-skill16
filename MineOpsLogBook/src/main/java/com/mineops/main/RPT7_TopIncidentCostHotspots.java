package com.mineops.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.mineops.util.HibernateUtil;

public class RPT7_TopIncidentCostHotspots {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== RPT7: Top Incident Cost Hotspots =====");

        System.out.print("Enter Month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter Year (YYYY): ");
        int year = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select s.mineId, sum(s.cost) " +
            "from SafetyIncident s " +
            "where month(s.incidentDate) = :month " +
            "and year(s.incidentDate) = :year " +
            "group by s.mineId " +
            "order by sum(s.cost) desc";

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("month", month);
        query.setParameter("year", year);

        List<Object[]> results = query.list();

        System.out.println("\n💰 Incident Cost Hotspots");
        System.out.println("--------------------------------");

        if (results.isEmpty()) {
            System.out.println("❌ No incident cost data found.");
        } else {
            for (Object[] row : results) {
                System.out.println(
                    "Mine ID: " + row[0] +
                    " | Total Cost: " + row[1]
                );
            }
        }

        session.close();
        sc.close();
    }
}
