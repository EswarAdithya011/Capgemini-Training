package com.lpu;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.*;
public class SaveOperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:postgresql://localhost:5432/lpu";
		String user="postgres";
		String password="root";
		try {
			//1st step load driver
			Class.forName("org.postgresql.Driver");
			System.out.println("driver is loaded");
			
			//2nd create connection
			Connection con=DriverManager.getConnection(url,user,password);
			System.out.println(con);
			
			//3rd Create statements
			//Statement stm=con.createStatement();
			
			PreparedStatement ps=con.prepareStatement("insert into student values(?,?,?,?)");
			ps.setInt(1, 10);
			ps.setString(2, "Sai");
			ps.setLong(3, 88888);
			ps.setDouble(4, 69.5);
			
			ps.execute();
			
			
			//4th step Execute query
			//stm.execute("insert into student values(4,'xyz',7098765679,99.5)");
			//stm.execute("insert into student values(5,'abc',567899876.89)");
			//stm.execute("update student set marks=89 where name='abc'");
			//stm.execute("delete from student where id=5");
			System.out.println("executed");
			
			//5th step close
			con.close();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}