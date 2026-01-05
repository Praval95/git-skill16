package com.mineops.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.mineops.util.HibernateUtil;

public class RPT3_GradeQualityLeaderboard {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== RPT3: Grade Quality Leaderboard =====");

        System.out.print("Enter Month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter Year (YYYY): ");
        int year = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select p.mineId, avg(p.grade) " +
            "from ProductionLog p " +
            "where month(p.logDate) = :month " +
            "and year(p.logDate) = :year " +
            "group by p.mineId " +
            "order by avg(p.grade) desc";

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("month", month);
        query.setParameter("year", year);

        List<Object[]> results = query.list();

        System.out.println("\n📊 Grade Quality Leaderboard");
        System.out.println("--------------------------------");

        if (results.isEmpty()) {
            System.out.println("❌ No production data found.");
        } else {
            for (Object[] row : results) {
                System.out.println("Mine ID: " + row[0] +
                                   " | Avg Grade: " + row[1]);
            }
        }

        session.close();
        sc.close();
    }
}
