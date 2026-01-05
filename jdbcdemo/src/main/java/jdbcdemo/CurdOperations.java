package jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class CurdOperations {

    // Database details
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "Praval@281";

    public static void main(String[] args) {

        insertCourse(101, "DBMS");
        updateCourse(101, "Database Management Systems");
    }

    
    public static void insertCourse(int id, String name) {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "INSERT INTO course VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);

            ps.executeUpdate();
            System.out.println("Insert successful");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public static void updateCourse(int id, String newName) {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "UPDATE course SET course_name = ? WHERE course_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, newName);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Update successful");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public static void deleteCourse(int id) {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "DELETE FROM course WHERE course_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Delete successful");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}