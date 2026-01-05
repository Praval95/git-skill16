package com.mineops.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.mineops.util.HibernateUtil;

public class RPT10_EquipmentNamesWithBreakdown {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== RPT10: Equipment Names With Breakdown Count =====");

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select e.name, count(u.usageId) " +
            "from Equipment e, EquipmentUsage u " +
            "where e.equipmentId = u.equipmentId " +
            "and e.mineId = :mineId " +
            "and u.breakdown = 'Y' " +
            "group by e.name " +
            "order by count(u.usageId) desc";

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("mineId", mineId);

        List<Object[]> results = query.list();

        System.out.println("\n🛠 Equipment Breakdown Report");
        System.out.println("----------------------------------");

        if (results.isEmpty()) {
            System.out.println("✅ No breakdown data found for this mine.");
        } else {
            for (Object[] row : results) {
                System.out.println(
                    "Equipment Name: " + row[0] +
                    " | Breakdown Count: " + row[1]
                );
            }
        }

        session.close();
        sc.close();
    }
}
