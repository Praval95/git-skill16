package com.mineops.main;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.mineops.util.HibernateUtil;

public class RPT9_DowntimeHoursLeaderboard {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== RPT9: Downtime Hours Leaderboard =====");

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();

        System.out.print("Enter From Date (YYYY-MM-DD): ");
        Date fromDate = Date.valueOf(sc.next());

        System.out.print("Enter To Date (YYYY-MM-DD): ");
        Date toDate = Date.valueOf(sc.next());

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select u.equipmentId, sum(u.downtimeHours) " +
            "from EquipmentUsage u " +
            "where u.mineId = :mineId " +
            "and u.usageDate between :fromDate and :toDate " +
            "group by u.equipmentId " +
            "order by sum(u.downtimeHours) desc";

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("mineId", mineId);
        query.setParameter("fromDate", fromDate);
        query.setParameter("toDate", toDate);

        List<Object[]> results = query.list();

        System.out.println("\n⏱ Downtime Hours Leaderboard");
        System.out.println("----------------------------------");

        if (results.isEmpty()) {
            System.out.println("❌ No downtime data found.");
        } else {
            for (Object[] row : results) {
                System.out.println(
                    "Equipment ID: " + row[0] +
                    " | Total Downtime Hours: " + row[1]
                );
            }
        }

        session.close();
        sc.close();
    }
}

