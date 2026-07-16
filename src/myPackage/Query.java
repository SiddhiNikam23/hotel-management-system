package myPackage;

public class Query {

    public static String insertRoom =
            "INSERT INTO room VALUES(?,?,?,?)";

    public static String readRoom =
            "SELECT * FROM room";

    public static String updateRoom =
            "UPDATE room SET roomType=?, price=?, status=? WHERE roomId=?";

    public static String deleteRoom =
            "DELETE FROM room WHERE roomId=?";


    public static String insertCustomer =
            "INSERT INTO customer VALUES(?,?,?,?,?)";

    public static String readCustomer =
            "SELECT * FROM customer";

    public static String updateCustomer =
            "UPDATE customer SET customerName=?, mobileNo=?, address=?, roomId=? WHERE customerId=?";

    public static String deleteCustomer =
            "DELETE FROM customer WHERE customerId=?";
}