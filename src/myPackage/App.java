package myPackage;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        RoomDao roomDao = new RoomDao();
        CustomerDao customerDao = new CustomerDao();

        // Run these ONLY ONCE to create database and tables
        // roomDao.createDatabase();
        // roomDao.createTable();
        // customerDao.createCustomerTable();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== HOTEL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. Add Room");
            System.out.println("6. View Rooms");
            System.out.println("7. Update Room");
            System.out.println("8. Delete Room");
            System.out.println("9. Exit");

            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();

            switch (choice) {

            // ================= CUSTOMER =================

            case 1:

                Customer customer = new Customer();

                System.out.print("Enter Customer ID : ");
                customer.setCustomerId(sc.nextInt());
                sc.nextLine();

                System.out.print("Enter Customer Name : ");
                customer.setCustomerName(sc.nextLine());

                System.out.print("Enter Mobile Number : ");
                customer.setMobileNo(sc.nextLine());

                System.out.print("Enter Address : ");
                customer.setAddress(sc.nextLine());

                System.out.print("Enter Room ID : ");
                customer.setRoomId(sc.nextInt());

                customerDao.insertCustomer(customer);
                System.out.println("customer added succesfully");

                break;

            case 2:
            	System.out.println("\n===== CUSTOMER LIST =====");
            	customerDao.readCustomer();
                break;

            case 3:

                Customer updateCustomer = new Customer();

                System.out.print("Enter Customer ID to Update : ");
                updateCustomer.setCustomerId(sc.nextInt());
                sc.nextLine();

                System.out.print("Enter New Customer Name : ");
                updateCustomer.setCustomerName(sc.nextLine());

                System.out.print("Enter New Mobile Number : ");
                updateCustomer.setMobileNo(sc.nextLine());

                System.out.print("Enter New Address : ");
                updateCustomer.setAddress(sc.nextLine());

                System.out.print("Enter New Room ID : ");
                updateCustomer.setRoomId(sc.nextInt());

                customerDao.updateCustomer(updateCustomer);

                break;
                
                
                
                

            case 4:

                System.out.print("Enter Customer ID to Delete : ");
                int customerId = sc.nextInt();

                System.out.print("Are you sure? (Y/N) : ");
                char confirm = sc.next().charAt(0);

                if (confirm == 'Y' || confirm == 'y') {

                    customerDao.deleteCustomer(customerId);

                } else {

                    System.out.println("Delete Cancelled.");

                }

                break;
                
                
                
                
                

            // ================= ROOM =================

            case 5:

                Room room = new Room();

                System.out.print("Enter Room ID : ");
                room.setRoomId(sc.nextInt());
                sc.nextLine();

                System.out.println("Select Room Type");
                System.out.println("1. Standard");
                System.out.println("2. Deluxe");
                System.out.println("3. Suite");
                System.out.print("Enter Choice : ");

                int roomChoice = sc.nextInt();
                sc.nextLine();

                switch (roomChoice) {

                case 1:
                    room.setRoomType("Standard");
                    break;

                case 2:
                    room.setRoomType("Deluxe");
                    break;

                case 3:
                    room.setRoomType("Suite");
                    break;

                default:
                    System.out.println("Invalid Room Type");
                    continue;
                }

                System.out.print("Enter Price : ");
                room.setPrice(sc.nextDouble());
                sc.nextLine();

                System.out.print("Enter Status (Available/Booked) : ");
                room.setStatus(sc.nextLine());

                roomDao.insertRoom(room);

                break;

            case 6:

            	System.out.println("\n===== ROOM LIST =====");
                roomDao.readRoom();

                break;
                
                
                
                
                

            case 7:

                Room updateRoom = new Room();

                System.out.print("Enter Room ID to Update : ");
                updateRoom.setRoomId(sc.nextInt());

                while (true) {

                    System.out.println("\nWhat do you want to update?");
                    System.out.println("1. Room Type");
                    System.out.println("2. Price");
                    System.out.println("3. Status");
                    System.out.println("4. Everything");
                    System.out.println("5. Save & Exit");

                    System.out.print("Enter Choice : ");
                    int updateChoice = sc.nextInt();
                    sc.nextLine();

                    switch (updateChoice) {

                    case 1:

                        System.out.println("Select Room Type");
                        System.out.println("1. Standard");
                        System.out.println("2. Deluxe");
                        System.out.println("3. Suite");

                        int type = sc.nextInt();
                        sc.nextLine();

                        switch (type) {
                        case 1:
                            updateRoom.setRoomType("Standard");
                            break;
                        case 2:
                            updateRoom.setRoomType("Deluxe");
                            break;
                        case 3:
                            updateRoom.setRoomType("Suite");
                            break;
                        }

                        break;

                    case 2:

                        System.out.print("Enter New Price : ");
                        updateRoom.setPrice(sc.nextDouble());
                        sc.nextLine();

                        break;

                    case 3:

                        System.out.print("Enter New Status : ");
                        updateRoom.setStatus(sc.nextLine());

                        break;

                    case 4:

                        System.out.println("Select Room Type");
                        System.out.println("1. Standard");
                        System.out.println("2. Deluxe");
                        System.out.println("3. Suite");

                        int fullType = sc.nextInt();
                        sc.nextLine();

                        switch (fullType) {
                        case 1:
                            updateRoom.setRoomType("Standard");
                            break;
                        case 2:
                            updateRoom.setRoomType("Deluxe");
                            break;
                        case 3:
                            updateRoom.setRoomType("Suite");
                            break;
                        }

                        System.out.print("Enter New Price : ");
                        updateRoom.setPrice(sc.nextDouble());
                        sc.nextLine();

                        System.out.print("Enter New Status : ");
                        updateRoom.setStatus(sc.nextLine());

                        break;

                    case 5:

                        roomDao.updateRoom(updateRoom);
                        System.out.println("Room Updated Successfully");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                        continue;
                    }

                    if (updateChoice == 5)
                        break;
                }

                break;
                
                
                
                
                
                
                
                

            

            case 8:

                System.out.print("Enter Room ID to Delete : ");
                int roomId = sc.nextInt();

                System.out.print("Are you sure? (Y/N) : ");
                char confirm1 = sc.next().charAt(0);

                if (confirm1 == 'Y' || confirm1 == 'y') {

                    roomDao.deleteRoom(roomId);

                } else {

                    System.out.println("Delete Cancelled.");

                }

                break;
                
                
                

                

            case 9:

                System.out.println("Thank You!");
                sc.close();
                System.exit(0);

                break;

            default:

                System.out.println("Invalid Choice!");

            }

        }

    }

}