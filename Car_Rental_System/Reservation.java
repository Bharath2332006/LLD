public class Reservation {
    int reservationId;
    Customer customer;
    Car car;
    int startDate;
    int endDate;
    public Reservation(int reservationId, Customer customer, Car car, int startDate, int endDate) {
        this.reservationId = reservationId;
        this.customer = customer;
        this.car = car;
        this.startDate = startDate;
        this.endDate = endDate;
    }
    public double Tot_Cost(){
        int days=endDate-startDate;
        return days*car.rentalPrice;

    }
}

