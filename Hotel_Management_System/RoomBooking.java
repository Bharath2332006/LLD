import java.time.LocalDate;
public class RoomBooking {
    int bookingId;
    Customer customer;
    Room room;
    LocalDate startDate;
    LocalDate endDate;
    public RoomBooking(int bookingId, Customer customer, Room room, LocalDate startDate, LocalDate endDate) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.startDate = startDate;
        this.endDate = endDate;
    }
    public void getBookingDetails(){
        System.out.println("booking ID: " + bookingId);
        System.out.println("Name: " + customer.name);
        System.out.println("Room No: " + room.roomNumber);
        System.out.println("check in date: " + startDate);
        System.out.println("check out date: " + endDate);
    }
}
