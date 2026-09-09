package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import db.DBConnection;
import model.student;

public class StudentDao implements StudentDaoInterface {

	boolean flag = false;

	@Override
	public boolean inserStudent(student s) {
		try {

			Connection con = DBConnection.createConnection();
			String q = "insert into info(name, college, city, par) values(?,?,?,?)";

			PreparedStatement pst = con.prepareStatement(q);

			pst.setString(1, s.getName());
			pst.setString(2, s.getCollegeNmae());
			pst.setString(3, s.getCity());
			pst.setDouble(4, s.getPercentage());

			pst.executeUpdate();
			flag = true;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	@Override
	public boolean delete(int roll) {
		
		boolean flag = false;
		try {
			
			Connection con = DBConnection.createConnection();
			String q = "delete from info where id = ?";
			PreparedStatement st = con.prepareStatement(q);
			
			st.setInt(1, roll);
			
			int result = st.executeUpdate();
			
			if (result > 0) {
				flag = true;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return flag;
	}

	@Override
	public boolean update(int roll, String update, int ch, student s) {

	    boolean flag = false;

	    try {
	        Connection con = DBConnection.createConnection();

	        String column = "";

	        if (ch == 1) {
	            column = "name";
	        } 
	        else if (ch == 2) {
	            column = "college";
	        } 
	        else if (ch == 3) {
	            column = "city";
	        } 
	        else if (ch == 4) {
	            column = "par";
	        }

	        String q = "update info set " + column + " = ? where id = ?";

	        PreparedStatement st = con.prepareStatement(q);

	        st.setString(1, update);
	        st.setInt(2, roll);

	        int result = st.executeUpdate();

	        if (result > 0) {
	            flag = true;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return flag;
	}

	@Override
	public void showAllStudent() {
		try {
			Connection con = DBConnection.createConnection();

			String q = "select * from info";

			Statement st = con.createStatement();

			ResultSet rs = st.executeQuery(q);

			while (rs.next()) {
				System.out.println();
				//System.out.println("-----------------------------------------");
				System.out.println("RollNo :- " + rs.getInt(1) + "\n" + "Name :-> " + rs.getString(2) + "\n"
						+ "College_Name :-> " + rs.getString(3) + "\n" + "city :-> " + rs.getString(4) + "\n"
						+ "persentege :-> " + rs.getDouble(5));
				System.out.println("-----------------------------------------------");
				
				
			}

		} catch (Exception e) {
			e.printStackTrace();

		}

	}

	@Override
	public boolean showStudentById(int roll) {
		boolean flag = false;
		
		try {
			Connection con = DBConnection.createConnection();

			String q = "select * from info where id =" +roll;

			Statement st = con.createStatement();

			ResultSet rs = st.executeQuery(q);

			while (rs.next()) {
				
				flag = true;
				
				System.out.println();
				//System.out.println("-----------------------------------------");
				System.out.println("RollNo :- " + rs.getInt(1) + "\n" + "Name :-> " + rs.getString(2) + "\n"
						+ "College_Name :-> " + rs.getString(3) + "\n" + "city :-> " + rs.getString(4) + "\n"
						+ "persentege :-> " + rs.getDouble(5));
				System.out.println("-----------------------------------------------");
				
				
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		
		return flag;
	}

}
