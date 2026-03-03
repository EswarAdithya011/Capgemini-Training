package com.lpu;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class employee_details {

	private static String url = "jdbc:postgresql://localhost:5432/lpu";
	private static String user = "postgres";
	private static String password = "root";
	private static Connection con;

	static {
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("driver is loaded");

			con = DriverManager.getConnection(url, user, password);
			System.out.println(con);

			Statement stm = con.createStatement();
			stm.execute("select * from employee");
			ResultSet rs = stm.getResultSet();
			while (rs.next()) {

				System.out.println(rs.getInt("id")); // int
				System.out.println(rs.getString("name")); // String
				System.out.println(rs.getDouble("sal")); // double
				System.out.println(rs.getString("email")); // String
				System.out.println(rs.getLong("phone")); // long
			}

			System.out.println("executed");

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}

	// insert only
	public static void saveEmployee() throws SQLException {

		Statement stm = con.createStatement();
		stm.execute("insert into employee values(10,'xyz',10.5,'@email',99999)");
		stm.execute("insert into employee values(11,'vamsi',12.5,'@email',35689)");
		stm.execute("insert into employee values(12,'ajay',10.7,'@email',2589)");
	}

	// UPDATE
	public static void updateEmployee() throws SQLException {

		Statement stm = con.createStatement();
		stm.execute("update employee set sal = 20.5 where id = 1");
	}

	// DELETE
	public static void deleteEmployee() throws SQLException {

		Statement stm = con.createStatement();
		stm.execute("delete from employee where id = 1");
	}

	public static void main(String[] args) {
		try {
			saveEmployee();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}