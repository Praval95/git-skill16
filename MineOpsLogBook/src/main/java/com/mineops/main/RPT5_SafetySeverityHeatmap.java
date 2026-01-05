package com.mineops.main;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.mineops.util.HibernateUtil;

public class RPT5_SafetySeverityHeatmap {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== RPT5: Safety Severity Heatmap =====");

        System.out.print("Enter From Date (YYYY-MM-DD): ");
        Date fromDate = Date.valueOf(sc.next());

        System.out.print("Enter To Date (YYYY-MM-DD): ");
        Date toDate = Date.valueOf(sc.next());

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select s.mineId, s.severity, count(s.incidentId) " +
            "from SafetyIncident s " +
            "where s.incidentDate between :fromDate and :toDate " +
            "group by s.mineId, s.severity " +
            "order by s.mineId asc, s.severity desc";

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("fromDate", fromDate);
        query.setParameter("toDate", toDate);

        List<Object[]> results = query.list();

        System.out.println("\n🚨 Safety Severity Heatmap");
        System.out.println("--------------------------------");

        if (results.isEmpty()) {
            System.out.println("❌ No incidents found in this period.");
        } else {
            for (Object[] row : results) {
                System.out.println(
                    "Mine ID: " + row[0] +
                    " | Severity: " + row[1] +
                    " | Incidents: " + row[2]
                );
            }
        }

        session.close();
        sc.close();
    }
}
