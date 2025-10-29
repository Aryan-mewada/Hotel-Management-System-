package hotel_management_system;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.util.Scanner;

public class Hotel_Management_System {
    private static final String url = "jdbc:mysql://localhost:3306/hotel_db";
    private static final String username = "root";
    private static final String password = "Aryan@123";
    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try{
            Connection con = DriverManager.getConnection(url,username,password);
            while(true){
                System.out.println();
                System.out.println("Hotel Management System");
                Scanner sc = new Scanner(System.in);
                System.out.println("0 : Exit");
                System.out.println("1 : Reserver Room");
                System.out.println("2 : View Reservation");
                System.out.println("3 : Get Room Number");
                System.out.println("4 : Update Reservation");
                System.out.println("5 : Delete Reservation");
                System.out.print("Choose an Option : ");
                int choice = sc.nextInt();
                switch(choice){
                    case 0 : {
                          exit();
                          sc.close();
                          return ;
                    }
                    case 1 : {
                        reserveRoom(con,sc);
                          break;
                    }
                    case 2 : {
                        viewReservations(con);
                        break;
                    }
                    case 3 : {
                        getRoomNumber(con,sc);
                        break;
                    }
                    case 4 : {
                        updateReservation(con,sc);
                        break;
                    }
                    case 5 : {
                        deleteReservation(con,sc);
                        break;
                    }
                    default : {
                        System.out.println("Invalid");
                    }
                }
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }catch(InterruptedException e){
            System.out.println(e.getMessage());
        }
    }
    
    private static void reserveRoom(Connection con,Scanner sc){
        sc.nextLine();
        System.out.println("Enter the Guest Name : ");
        String name = sc.nextLine();
        System.out.println("Enter the Room Number : ");
        int room_no = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the Contact Number : ");
        String contact = sc.nextLine();
        String sql = "INSERT INTO Reservations(guest_name,room_number,contact_number) VALUES ("
                +"'"+name+"',"+
                room_no+","+
                "'"+contact+"'"
                +")";
        try(Statement stmt = con.createStatement()){
            int affected_rows = stmt.executeUpdate(sql);
            if(affected_rows > 0){
                System.out.println("insert successful."+affected_rows+" row(s) affected");
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }           
    }
    
    private static void viewReservations(Connection con){
        try(Statement stmt = con.createStatement()){
            ResultSet rs = stmt.executeQuery("Select * from Reservations");
            while(rs.next()){
                int id = rs.getInt("reservation_id");
                String name = rs.getString("guest_name");
                int room_number = rs.getInt("room_number");
                String contact_number = rs.getString("contact_number");
                String reservation_time = rs.getString("reservation_time");
                System.out.println("Reservation_ID : "+id);
                System.out.println("Name : "+name);
                System.out.println("Room_number : "+room_number);
                System.out.println("Contact_number : "+contact_number);
                System.out.println("Reservation_time : "+reservation_time);
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    
    private static void getRoomNumber(Connection con,Scanner sc){
        System.out.print("\nEnter The ID to Find a Room Number : ");
        int find_id = sc.nextInt();
        sc.nextLine();
        System.out.print("\nEnter the Name to Find a Room Number : ");
        String find_name = sc.nextLine();
        int find_room_number = 0;
        boolean find = false;
        try(Statement stmt = con.createStatement()){
            ResultSet rs = stmt.executeQuery("Select * from Reservations");
            while(rs.next()){
                int id = rs.getInt("reservation_id");
                String name = rs.getString("guest_name");
                int room_number = rs.getInt("room_number");
                if(id == find_id && name.equalsIgnoreCase(find_name)){
                    find_room_number = room_number;
                    find = true;
                    break;
                }
            }
            if(find){
                System.out.println("Your Room Number is : "+find_room_number);
            }else{
                System.out.println("Not Found!!!!^");
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    
    private static void updateReservation(Connection con,Scanner sc){
        System.out.println("Enter the Reservation id : ");
        int Reservation_id = sc.nextInt();
        sc.nextLine();
        if(!reservationExists(con,Reservation_id)){
            System.out.println("Resrevation Id not Exists....");
            return;
        }
        System.out.print("\nEnter the new Guest Name : ");
        String new_guest_name = sc.nextLine();
        System.out.print("\nEnter the new Room Number : ");
        int new_room_number = sc.nextInt();
        sc.nextLine();
        System.out.print("\nEnter the new Contact Number : ");
        String new_contact_number = sc.nextLine();
        String sql = "Update Reservations set guest_name = '"+new_guest_name+"',"
                                             +"room_number = "+new_room_number+ ","+
                                              "contact_number = '"+new_contact_number+"' "+
                                               "Where reservation_id = "+Reservation_id;
        try(Statement stmt = con.createStatement()){
            int affected_rows = stmt.executeUpdate(sql);
            if(affected_rows > 0){
                System.out.println("update successful."+affected_rows+" row(s) affected");
            }else{
                System.out.println("update Failed");
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    
    private static void deleteReservation(Connection con,Scanner sc){
        System.out.println("Enter the Reservation id : ");
        int Reservation_id = sc.nextInt();
        if(!reservationExists(con,Reservation_id)){
            System.out.println("Resrevation Id not Exists....");
            return;
        }
        String sql = "delete from Reservations where reservation_id  = "+Reservation_id;
        try(Statement stmt = con.createStatement()){
            int affetcted_row = stmt.executeUpdate(sql);
            if(affetcted_row > 0){
                System.out.println("delete successful."+affetcted_row+" row(s) affected");
            }else{
                System.out.println("Delete Failed");
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    
    private static boolean reservationExists(Connection con,int Reservation_id){
        String sql = "SELECT * FROM Reservations where reservation_id = "+Reservation_id;
        try(Statement stmt = con.createStatement()){
            ResultSet rs = stmt.executeQuery(sql);
            if(rs.next()){
                return true;
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }
    
    public static void exit() throws InterruptedException{
        int i = 5;
        System.out.print("exiting");
        while(i != 0){
            System.out.print(".");
            Thread.sleep(500);
            i--;
        }
        System.out.println();
    }
}