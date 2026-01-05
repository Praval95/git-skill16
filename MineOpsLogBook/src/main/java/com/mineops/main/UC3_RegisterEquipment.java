package com.mineops.main;

import java.time.LocalDate;
import java.util.Scanner;
import com.mineops.dao.EquipmentDAO;
import com.mineops.entity.Equipment;

public class UC3_RegisterEquipment {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EquipmentDAO dao = new EquipmentDAO();

        System.out.println("----- REGISTER EQUIPMENT -----");

        System.out.print("Enter Equipment ID: ");
        int equipmentId = sc.nextInt();

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Equipment Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Status (WORKING/MAINTENANCE/BROKEN): ");
        String status = sc.nextLine();

        System.out.print("Enter Purchase Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        Equipment e = new Equipment(equipmentId, mineId, name, type, status, date);
        dao.registerEquipment(e);

        sc.close();
    }
}
