package com.mineops.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.mineops.util.HibernateUtil;

public class RPT4_HighVolumeMines {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== RPT4: High-Volume Mines =====");

        System.out.print("Enter Month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter Year (YYYY): ");
        int year = sc.nextInt();

        System.out.print("Enter Minimum Tonnes Threshold: ");
        double minTonnes = sc.nextDouble();

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select p.mineId, sum(p.tonnes) " +
            "from ProductionLog p " +
            "where month(p.logDate) = :month " +
            "and year(p.logDate) = :year " +
            "group by p.mineId " +
            "having sum(p.tonnes) > :minTonnes " +
            "order by sum(p.tonnes) desc";

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("month", month);
        query.setParameter("year", year);
        query.setParameter("minTonnes", minTonnes);

        List<Object[]> results = query.list();

        System.out.println("\n🚜 High-Volume Mines Report");
        System.out.println("--------------------------------");

        if (results.isEmpty()) {
            System.out.println("❌ No mines crossed the threshold.");
        } else {
            for (Object[] row : results) {
                System.out.println("Mine ID: " + row[0] +
                                   " | Total Tonnes: " + row[1]);
            }
        }

        session.close();
        sc.close();
    }
}
