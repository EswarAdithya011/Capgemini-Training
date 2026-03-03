package com.lpu;

import java.sql.*;
import java.util.Scanner;

public class EmployeeUserInPut {

    private static String url = "jdbc:postgresql://localhost:5432/lpu";
    private static String user = "postgres";
    private static String password = "root";

    private static Connection con;
    private static Scanner sc = new Scanner(System.in);

    static {
        try {
            Class.forName("org.postgresql.Driver");
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public static void update() throws SQLException {

        System.out.print("Enter new name : ");
        String name = sc.next();

        System.out.print("Enter id : ");
        int id = sc.nextInt();

        PreparedStatement ps =
                con.prepareStatement(
                        "update employee set name=? where id=?");

        ps.setString(1, name);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();
        System.out.println(rows + " record updated");
    }

    // FETCH (all employees)
    public static void fetch() throws SQLException {

        PreparedStatement ps =
                con.prepareStatement("select * from employee");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getDouble("sal") + " " +
                    rs.getString("email") + " " +
                    rs.getLong("phone")
            );
        }
    }

    // DELETE
    public static void delete() throws SQLException {

        System.out.print("Enter id to delete : ");
        int id = sc.nextInt();

        PreparedStatement ps =
                con.prepareStatement(
                        "delete from employee where id=?");

        ps.setInt(1, id);

        int rows = ps.executeUpdate();
        System.out.println(rows + " record deleted");
    }

    public static void main(String[] args) {

        try {

            System.out.println("1.Update");
            System.out.println("2.Fetch");
            System.out.println("3.Delete");

            System.out.print("Enter choice : ");
            int ch = sc.nextInt();

            if (ch == 1)
                update();
            else if (ch == 2)
                fetch();
            else if (ch == 3)
                delete();

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}