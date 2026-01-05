package com.mineops.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.mineops.util.HibernateUtil;

public class RPT2_ProductionWithMineNames {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== RPT2: Production With Mine Names =====");

        System.out.print("Enter Month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter Year (YYYY): ");
        int year = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select m.name, sum(p.tonnes) " +
            "from MineSite m, ProductionLog p " +
            "where m.mineId = p.mineId " +
            "and month(p.logDate) = :month " +
            "and year(p.logDate) = :year " +
            "group by m.name " +
            "order by sum(p.tonnes) desc";

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("month", month);
        query.setParameter("year", year);

        List<Object[]> results = query.list();

        System.out.println("\n📊 Executive Production Summary");
        System.out.println("----------------------------------");

        if (results.isEmpty()) {
            System.out.println("❌ No production data found.");
        } else {
            for (Object[] row : results) {
                System.out.println("Mine Name: " + row[0] + 
                                   " | Total Tonnes: " + row[1]);
            }
        }

        session.close();
        sc.close();
    }
}
