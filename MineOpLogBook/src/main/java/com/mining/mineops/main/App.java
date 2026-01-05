package com.mining.mineops.main;

import java.util.Scanner;
import com.mining.mineops.dao.MineSiteDAO;
import com.mining.mineops.entity.MineSite;

public class App {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        MineSiteDAO dao = new MineSiteDAO();
        
        while(true) {
            System.out.println("\n===== Mine Operations LogBook =====");
            System.out.println("1. Add Mine");
            System.out.println("2. View Mine");
            System.out.println("3. View All Mines");
            System.out.println("4. Update Mine Status");
            System.out.println("5. Delete Mine");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            
            int ch = sc.nextInt();
            
            switch(ch) {
                
                case 1:
                    System.out.print("Mine ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Location: ");
                    String location = sc.nextLine();
                    System.out.print("Status (ACTIVE/INACTIVE): ");
                    String status = sc.nextLine();
                    
                    MineSite mine = new MineSite();
                    mine.setMineId(id);
                    mine.setName(name);
                    mine.setLocation(location);
                    mine.setStatus(status);
                    
                    System.out.println(dao.addMineSite(mine));
                    break;

                case 2:
                    System.out.print("Enter Mine ID: ");
                    System.out.println(dao.getMine(sc.nextInt()));
                    break;
                    
                case 3:
                    dao.getAllMines().forEach(System.out::println);
                    break;
                    
                case 4:
                    System.out.print("Mine ID: ");
                    int mid = sc.nextInt(); sc.nextLine();
                    System.out.print("New Status: ");
                    String newStatus = sc.nextLine();
                    System.out.println(dao.updateMineStatus(mid, newStatus));
                    break;
                    
                case 5:
                    System.out.print("Mine ID to delete: ");
                    System.out.println(dao.deleteMine(sc.nextInt()));
                    break;
                    
                case 0:
                    System.out.println("👋 Exiting Program...");
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid option!");
            }
        }
    }
}
