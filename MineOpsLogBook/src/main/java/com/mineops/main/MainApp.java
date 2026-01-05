package com.mineops.main;

import java.util.Scanner;
import com.mineops.dao.MineSiteDAO;
import com.mineops.entity.MineSite;

public class MainApp {

    public static void main(String[] args) {

    	Scanner sc = new Scanner(System.in);

        MineSiteDAO dao = new MineSiteDAO();

        System.out.println("----- REGISTER MINE SITE -----");

        System.out.print("Enter Mine ID: ");
        int id = sc.nextInt();

        if(dao.mineExists(id)) {
            System.out.println("❌ Mine ID already exists. Try another.");
            return;
        }

        MineSite m = new MineSite();
        m.setMineId(id);

        sc.nextLine(); // buffer clear
        System.out.print("Enter Mine Name: ");
        m.setName(sc.nextLine());

        System.out.print("Enter Mine Location: ");
        m.setLocation(sc.nextLine());

        System.out.print("Enter Status (ACTIVE/INACTIVE): ");
        m.setStatus(sc.nextLine());

        dao.registerMineSite(m);
        sc.close();
    }
}
