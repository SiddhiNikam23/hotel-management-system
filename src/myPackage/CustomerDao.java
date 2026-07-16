package myPackage;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;



public class CustomerDao {
//	public void createDatabase() {
//
//	    try {
//
//	    	
//	        Connection conn = DB.connect(""); // this means connect to only mysql server and not other server 
//	        Statement stm = conn.createStatement();
//	        String query = "CREATE DATABASE hotel_db";
//	        stm.execute(query);
//	        System.out.println("Database Created Successfully");
//
//	        conn.close();
//
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	    }
//	}
	
	
	
	public void createCustomerTable() {

	    try {

	        Connection conn = DB.connect("hotel_db");
	        Statement stm = conn.createStatement();

	        String query =
	                "CREATE TABLE customer(" +
	                "customerId INT PRIMARY KEY," +
	                "customerName VARCHAR(100)," +
	                "mobileNo VARCHAR(15)," +
	                "address VARCHAR(100)," +
	                "roomId INT," +
	                "FOREIGN KEY(roomId) REFERENCES room(roomId))";

	        stm.execute(query);

	        System.out.println("Customer Table Created Successfully");

	        conn.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


	public void insertCustomer(Customer customer) {

	    try {

	        Connection conn = DB.connect("hotel_db");

	        PreparedStatement ps = conn.prepareStatement(Query.insertCustomer);

	        ps.setInt(1, customer.getCustomerId());
	        ps.setString(2, customer.getCustomerName());
	        ps.setString(3, customer.getMobileNo());
	        ps.setString(4, customer.getAddress());
	        ps.setInt(5, customer.getRoomId());

	        int rows = ps.executeUpdate();

	        if (rows > 0) {

	            PreparedStatement ps2 = conn.prepareStatement(
	                    "UPDATE room SET status='Booked' WHERE roomId=?");

	            ps2.setInt(1, customer.getRoomId());

	            ps2.executeUpdate();

	            System.out.println("Customer Added Successfully");
	        }

	        conn.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	
	
	
	
	public void readCustomer() {

	    try {

	        Connection conn = DB.connect("hotel_db");

	        Statement stm = conn.createStatement();

	        ResultSet rs = stm.executeQuery(Query.readCustomer);

	        while (rs.next()) {

	            System.out.println("----------------------------");
	            System.out.println("Customer ID   : " + rs.getInt("customerId"));
	            System.out.println("Customer Name : " + rs.getString("customerName"));
	            System.out.println("Mobile No     : " + rs.getString("mobileNo"));
	            System.out.println("Address       : " + rs.getString("address"));
	            System.out.println("Room ID       : " + rs.getInt("roomId"));
	            System.out.println("----------------------------");
	        }

	        conn.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	
	
	


	public void updateCustomer(Customer customer) {

	    try {

	        Connection conn = DB.connect("hotel_db");

	        PreparedStatement ps = conn.prepareStatement(Query.updateCustomer);

	        ps.setString(1, customer.getCustomerName());
	        ps.setString(2, customer.getMobileNo());
	        ps.setString(3, customer.getAddress());
	        ps.setInt(4, customer.getRoomId());
	        ps.setInt(5, customer.getCustomerId());

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Customer Updated Successfully");
	        } else {
	            System.out.println("Customer ID Not Found");
	        }

	        conn.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	
	
	
	
	
	

	public void deleteCustomer(int customerId) {

	    try {

	        Connection conn = DB.connect("hotel_db");

	        // Find the room assigned to this customer
	        PreparedStatement ps1 = conn.prepareStatement(
	                "SELECT roomId FROM customer WHERE customerId=?");

	        ps1.setInt(1, customerId);

	        ResultSet rs = ps1.executeQuery();

	        int roomId = 0;

	        if (rs.next()) {
	            roomId = rs.getInt("roomId");
	        }

	        // Delete the customer
	        PreparedStatement ps2 = conn.prepareStatement(Query.deleteCustomer);

	        ps2.setInt(1, customerId);

	        int rows = ps2.executeUpdate();

	        if (rows > 0) {

	            // Make the room available again
	            PreparedStatement ps3 = conn.prepareStatement(
	                    "UPDATE room SET status='Available' WHERE roomId=?");

	            ps3.setInt(1, roomId);

	            ps3.executeUpdate();

	            System.out.println("Customer Deleted Successfully");

	        } else {

	            System.out.println("Customer ID Not Found");

	        }

	        conn.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}



	
	
	
			
		
		
	
	
	
	
	
	
	
	

}
