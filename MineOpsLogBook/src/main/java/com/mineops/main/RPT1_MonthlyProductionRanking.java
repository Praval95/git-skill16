package com.mineops.main;

import java.util.*;
import org.hibernate.*;
import com.mineops.util.HibernateUtil;

public class RPT1_MonthlyProductionRanking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("===== RPT1: Monthly Production Ranking =====");

        System.out.print("Enter Month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter Year (YYYY): ");
        int year = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select p.mineId, sum(p.tonnes) " +
            "from ProductionLog p " +
            "where month(p.logDate) = :month " +
            "and year(p.logDate) = :year " +
            "group by p.mineId " +
            "order by sum(p.tonnes) desc";

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("month", month);
        query.setParameter("year", year);

        List<Object[]> results = query.list();

        System.out.println("\n🏆 Monthly Production Leaderboard 🏆");
        System.out.println("----------------------------------");

        if (results.isEmpty()) {
            System.out.println("❌ No production records found.");
        } else {
            for (Object[] row : results) {
                System.out.println("Mine ID: " + row[0] + " | Total Tonnes: " + row[1]);
            }
        }

        session.close();
        sc.close();
    }
}
