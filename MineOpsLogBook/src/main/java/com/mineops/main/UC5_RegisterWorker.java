package com.mineops.main;

import java.util.Scanner;

import org.hibernate.Session;

import com.mineops.dao.WorkerDAO;
import com.mineops.entity.MineSite;
import com.mineops.entity.Worker;
import com.mineops.util.HibernateUtil;

public class UC5_RegisterWorker {

    public static void main(String[] args) {

    	Scanner sc = new Scanner(System.in);

        WorkerDAO dao = new WorkerDAO();

        System.out.println("----- REGISTER WORKER -----");

        System.out.print("Enter Worker ID: ");
        int workerId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();
        sc.nextLine();

        // check if mine exists
        Session session = HibernateUtil.getSessionFactory().openSession();
        MineSite mine = session.get(MineSite.class, mineId);
        session.close();

        if(mine == null) {
            System.out.println("❌ Mine ID does not exist! Register mine first.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Role: ");
        String role = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        Worker w = new Worker(workerId, mineId, name, role, phone);
        dao.saveWorker(w);
    }
}
