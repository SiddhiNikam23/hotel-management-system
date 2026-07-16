package myPackage;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;



public class RoomDao {
	public void createDatabase() {

	    try {

	    	
	        Connection conn = DB.connect(""); // this means connect to only mysql server and not other server 
	        Statement stm = conn.createStatement();
	        String query = "CREATE DATABASE hotel_db";
	        stm.execute(query);
	        System.out.println("Database Created Successfully");

	        conn.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	
	
	public void createTable() {

	    try {

	        Connection conn = DB.connect("hotel_db");
	        Statement stm = conn.createStatement(); //create a messenger that can send mge 
	        String query =
	        	    "CREATE TABLE room(" +
	        	    "roomId INT PRIMARY KEY," +
	        	    "roomType VARCHAR(50)," +
	        	    "price DOUBLE," +
	        	    "status VARCHAR(20))";

	        stm.execute(query);
	        System.out.println("Table Created Successfully");
	        conn.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


	//insert room method 
	public void insertRoom(Room room) {

	    try {

	        Connection conn = DB.connect("hotel_db");

	        PreparedStatement ps = conn.prepareStatement(Query.insertRoom);

	        ps.setInt(1, room.getRoomId());
	        ps.setString(2, room.getRoomType());
	        ps.setDouble(3, room.getPrice());
	        ps.setString(4, room.getStatus());

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Room Added Successfully");
	        }

	        conn.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	
	
	
	
	public void readRoom() {

	    try {

	        Connection conn = DB.connect("hotel_db");

	        Statement stm = conn.createStatement();

	        ResultSet rs = stm.executeQuery(Query.readRoom);

	        while (rs.next()) {

	            System.out.println("----------------------------");
	            System.out.println("Room ID   : " + rs.getInt("roomId"));
	            System.out.println("Room Type : " + rs.getString("roomType"));
	            System.out.println("Price     : " + rs.getDouble("price"));
	            System.out.println("Status    : " + rs.getString("status"));
	            System.out.println("----------------------------");
	        }

	        conn.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	
	
	
	


	public void updateRoom(Room room) {

	    try {

	        Connection conn = DB.connect("hotel_db");

	        PreparedStatement ps = conn.prepareStatement(Query.updateRoom);

	        ps.setString(1, room.getRoomType());
	        ps.setDouble(2, room.getPrice());
	        ps.setString(3, room.getStatus());
	        ps.setInt(4, room.getRoomId());

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Room Updated Successfully");
	        } else {
	            System.out.println("Room ID Not Found");
	        }

	        conn.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


	
	
	
	
	
	
	

	public void deleteRoom(int roomId) {

	    try {

	        Connection conn = DB.connect("hotel_db");

	        PreparedStatement ps = conn.prepareStatement(Query.deleteRoom);

	        ps.setInt(1, roomId);

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Room Deleted Successfully");
	        } else {
	            System.out.println("Room ID Not Found");
	        }

	        conn.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}



	
	
	
			
		
		
	
	
	
	
	
	
	
	

}
