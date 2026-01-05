package com.mineops.main;

import java.time.LocalDate;
import java.util.Scanner;

import org.hibernate.Session;

import com.mineops.dao.ProductionLogDAO;
import com.mineops.entity.*;
import com.mineops.util.HibernateUtil;

public class UC7_RecordProduction {

    public static void main(String[] args) {

    	Scanner sc = new Scanner(System.in);

        ProductionLogDAO dao = new ProductionLogDAO();

        System.out.println("----- RECORD DAILY PRODUCTION -----");

        System.out.print("Enter Production ID: ");
        int pid = sc.nextInt();

        System.out.print("Enter Mine ID: ");
        int mid = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();
        MineSite mine = session.get(MineSite.class, mid);

        if(mine == null) {
            System.out.println("❌ Mine ID does not exist!");
            session.close();
            return;
        }

        System.out.print("Enter Tonnes Extracted: ");
        double tonnes = 0;
        while(true) {
            try {
                System.out.print("Enter Tonnes Extracted: ");
                tonnes = Double.parseDouble(sc.nextLine().trim());
                if(tonnes <= 0) {
                    System.out.println("❌ Tonnes must be positive!");
                    continue;
                }
                break;
            } catch(Exception e) {
                System.out.println("⚠️ Invalid number! Enter numeric value only.");
            }
        }


        if (tonnes <= 0) {
            System.out.println("❌ Invalid! Tonnes must be > 0");
            return;
        }

        System.out.print("Enter Ore Grade (0-100): ");
        double grade = sc.nextDouble();
        sc.nextLine();

        if (grade < 0 || grade > 100) {
            System.out.println("❌ Invalid! Grade must be 0 to 100");
            return;
        }

        System.out.print("Enter Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        System.out.print("Enter Shift ID (optional) or press ENTER to skip: ");
        String shiftInput = sc.nextLine();
        Integer shiftId = (shiftInput.trim().isEmpty()) ? null : Integer.parseInt(shiftInput.trim());


        // If shift is provided, check if it exists
        if(shiftId != null) {
            ShiftLog shift = session.get(ShiftLog.class, shiftId);
            if(shift == null) {
                System.out.println("⚠️ Warning! Shift ID not found, storing NULL value.");
                shiftId = null;
            }
        }

        session.close();

        ProductionLog p = new ProductionLog(pid, mid, date, tonnes, grade, shiftId);
        dao.saveProduction(p);

        sc.close();
    }
}
