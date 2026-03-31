public class Car {
    int carid;
    String make;
    String model;
    int year;
    String licensePlate;
    double rentalPrice;
    CarType type;
    CarStatus status;

    public Car(int carid,String make ,String model,int year,String licensePlate,double rentalPrice,CarType type) {
        this.carid=carid;
        this.make = make;
        this.model = model;
        this.year = year;
        this.licensePlate = licensePlate;
        this.rentalPrice = rentalPrice;
        this.type = type;
        this.status = CarStatus.AVAILABLE;
    }
    public boolean isAvailable() {
        return status == CarStatus.AVAILABLE;
    }
}
