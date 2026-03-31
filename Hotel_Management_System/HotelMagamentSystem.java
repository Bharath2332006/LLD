import java.util.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class HotelMagamentSystem {
    Map<Integer,Room> rooms=new HashMap<>();
    Map<Integer,RoomBooking> reservations=new HashMap<>();
    public void addRoom(int roomNumber,Room room){
        this.rooms.put(roomNumber, room);
    }
    public boolean isRoomAvailable(int roomNum){
        Room room=rooms.get(roomNum);
        if(room==null){
            System.out.println("Room Not Found");
            return false;
        }
        return room.isAvailable();
    }
    public boolean  isRoomChoosen(int roomNum){
        Room room=rooms.get(roomNum);
        if(room.chooesen()) return true;
        return false;
    }
    public void roomprocessing(int roomNum){
        Room room=rooms.get(roomNum);
        room.changeit();
        return;
    }

    public void CreateBooking(int bookingId, Customer customer, Room room, LocalDate startDate, LocalDate endDate){
        if(!room.isAvailable()){
            System.out.println("Room Not Avaliable");
            return;
        }
        RoomBooking Rb=new RoomBooking(bookingId, customer, room, startDate, endDate);
        long days = ChronoUnit.DAYS.between(startDate, endDate);
        if(days <= 0){

            System.out.println("Invalid Dates!");
            return;
        }
        double totalamount=days*room.roomCost;
        Billing bill=new Payment();
        bill.pay(totalamount);
        room.status=RoomStatus.BOOKED;
        reservations.put(bookingId,Rb);
        
        generateInvoice(bookingId, customer, room, startDate, endDate, totalamount,room.status);

    }
    public void generateInvoice(int bookingId,Customer cust, Room room ,LocalDate startDate, LocalDate endDate, double totalAmount,RoomStatus status){
        System.out.println();
        System.out.println("|||||||||||||| INVOICE ||||||||||||||||||||||||||||||");
        System.out.println("Booking id :" + bookingId);
        System.out.println("customer Name: " + cust.name);
        System.out.println("Room Number: " + room.roomNumber);
        System.out.println("Check in Date: " + startDate);
        System.out.println("Check out Date: " + endDate);
        System.out.println("Total Amount: " + totalAmount);
        System.out.println("Room Status: " + status);
        System.out.println("|||||||||||||||||||||| ||||||||||||||||||||||||||||||");
        System.out.println();
    }
    public void cancelBooking(int bookingId){
         System.out.println();
        RoomBooking booking=reservations.get(bookingId);
        if(booking!=null){
            booking.room.status=RoomStatus.AVAILABLE;
            roomprocessing(booking.room.roomNumber);
            System.out.println();
            reservations.remove(bookingId);
            System.out.println(" ********************* Booking Cancelled Success *****************************");
            System.out.println();
            return;
        }else{
            System.out.println();
            System.out.println("Booking Not Found");
            System.out.println();
            return;
        }
    }

    public void setRooms(Map<Integer, Room> rooms) {
        this.rooms = rooms;
    }
    public void setReservations(Map<Integer, RoomBooking> reservations) {
        this.reservations = reservations;
    }
    public Map<Integer, Room> getRooms() {
        return rooms;
    }
    public Map<Integer, RoomBooking> getReservations() {
        return reservations;
    }


    

}
