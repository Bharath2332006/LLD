import java.time.LocalDate;
import java.util.*;
public class main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int custId=1;
        HotelMagamentSystem hms=new HotelMagamentSystem();
        Room room1=new Room(1,1,1000,RoomStatus.AVAILABLE);
        hms.addRoom(1, room1);
        Room room2=new Room(2,1,1000,RoomStatus.AVAILABLE);
        hms.addRoom(2, room2);
        Room room3=new Room(3,1,1000,RoomStatus.AVAILABLE);
        hms.addRoom(3, room3);
        Room room4=new Room(4,1,1000,RoomStatus.AVAILABLE);
        hms.addRoom(4, room4);
        Room room5=new Room(5,1,1000,RoomStatus.AVAILABLE);
        hms.addRoom(5, room5);
        Room room6=new Room(6,1,1000,RoomStatus.AVAILABLE);
        hms.addRoom(6, room6);
        System.out.println();
        System.out.println();
        System.out.println(" || Welcome to Bharath Hotal Booking System ||");
        System.out.println();
        System.out.println();
        ol:
        while (true) { 
            System.out.println();
            System.out.println("Enter Option");
            System.out.println("See Available Rooms -1");
            System.out.println("book Room           -2");
            System.out.println("cancel Booking      -3");
            System.out.println("Exit                -0");
            System.out.println();
            int op=sc.nextInt();
            if(op==1){
                for(Map.Entry<Integer, Room> entry : hms.getRooms().entrySet()){
                    if(entry.getValue().isAvailable()){
                        System.out.println();
                        System.out.println("Room Number:"+entry.getValue().roomNumber);
                        System.out.println("Floor:"+entry.getValue().floor);
                        System.out.println("Room Cost:"+entry.getValue().roomCost);
                        System.out.println();
                    }
                }
            }
            else if(op==2){
                System.out.println();
                sc.nextLine();
                System.out.println("Enter customer Name:");
                String name=sc.nextLine();
                System.out.println("Enter Phone Number:");
                int phoneNo=sc.nextInt();
                System.out.println("Enter ID proof[name ,DOB, aadhar number]:");
                List<String> idProof=new ArrayList<>();
                idProof.add(sc.next());
                idProof.add(sc.next());
                idProof.add(sc.next());
                Customer cust=new Customer(custId,name,phoneNo,idProof);
                System.out.println("Enter Room Number:");
                int room_no=sc.nextInt();
                while(hms.isRoomChoosen(room_no)){
                    
                    System.out.println("The Choosen Room is already in processing ");
                    System.out.println(" Choosen another room");
                    room_no=sc.nextInt();
                    if(!hms.isRoomAvailable(room_no)) {
                        System.out.println("Room Not Available");
                        System.out.println("Sorry  If u tryed all roomes mean enter -1 ");
                    }
                    if(room_no==-1) break ol;
                }
                hms.roomprocessing(room_no);
                

                

                if(!hms.isRoomAvailable(room_no)){
                    System.out.println();
                    System.out.println("Room Not Available");
                    System.out.println();
                }
                else{
                    Room room=hms.getRooms().get(room_no);
                    System.out.println("Enter Check in Date of this month :");
                    String s1=sc.next();
                    LocalDate checkIn=LocalDate.parse(s1);
                    System.out.println("Enter Check out Date of this month:");
                    String s2=sc.next();
                    LocalDate checkOut=LocalDate.parse(s2);
                    hms.CreateBooking(custId, cust, room, checkIn, checkOut);
                    custId++;
                }
                
            }

            else if(op==3){
                System.out.println("Enter ur Booking Id : ");
                int BId=sc.nextInt();
                hms.cancelBooking(BId);
            }
            else if(op==0){
                System.out.println();
                System.out.println("Thank you for using Bharath Hotel Booking System");
                System.out.println();
                break;
            }


        }





        

    }
}
