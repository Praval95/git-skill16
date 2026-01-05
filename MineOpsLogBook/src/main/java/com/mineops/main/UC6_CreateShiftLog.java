package com.mineops.main;

import java.time.LocalDate;
import java.util.Scanner;

import org.hibernate.Session;

import com.mineops.dao.ShiftLogDAO;
import com.mineops.entity.MineSite;
import com.mineops.entity.ShiftLog;
import com.mineops.entity.Worker;
import com.mineops.util.HibernateUtil;

public class UC6_CreateShiftLog {

    public static void main(String[] args) {

    	Scanner sc = new Scanner(System.in);

        ShiftLogDAO dao = new ShiftLogDAO();

        System.out.println("----- CREATE SHIFT LOG -----");

        System.out.print("Enter Shift ID: ");
        int shiftId = sc.nextInt();

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();
        MineSite mine = session.get(MineSite.class, mineId);

        if(mine == null) {
            System.out.println("❌ Mine ID does not exist!");
            session.close();
            return;
        }

        System.out.print("Enter Supervisor ID: ");
        int supervisorId = sc.nextInt();
        sc.nextLine();

        Worker supervisor = session.get(Worker.class, supervisorId);
        session.close();

        if(supervisor == null) {
            System.out.println("❌ Supervisor ID does not exist!");
            return;
        }

        System.out.print("Enter Shift Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        System.out.print("Enter Shift Type (DAY/NIGHT): ");
        String type = sc.nextLine();

        ShiftLog s = new ShiftLog(shiftId, mineId, date, type, supervisorId);
        dao.saveShift(s);

        sc.close();
    }
}
