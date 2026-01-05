package com.mineops.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.mineops.util.HibernateUtil;

public class RPT8_EquipmentBreakdownLeaderboard {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== RPT8: Equipment Breakdown Leaderboard =====");

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select u.equipmentId, count(u.usageId) " +
            "from EquipmentUsage u " +
            "where u.mineId = :mineId " +
            "and u.breakdown = 'Y' " +
            "group by u.equipmentId " +
            "order by count(u.usageId) desc";

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("mineId", mineId);

        List<Object[]> results = query.list();

        System.out.println("\n🔧 Equipment Breakdown Leaderboard");
        System.out.println("----------------------------------");

        if (results.isEmpty()) {
            System.out.println("✅ No breakdowns found for this mine.");
        } else {
            for (Object[] row : results) {
                System.out.println(
                    "Equipment ID: " + row[0] +
                    " | Breakdown Count: " + row[1]
                );
            }
        }

        session.close();
        sc.close();
    }
}
