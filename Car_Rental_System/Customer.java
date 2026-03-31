import java.util.*;
public class Customer {
    String name;
    String ContactNumber;
    List<String> drivingLicenses;
    public Customer(String name, String contactNumber, List<String> drivingLicenses) {
        this.name = name;
        this.ContactNumber = contactNumber;
        this.drivingLicenses = drivingLicenses;
    }
    public void addDrivingLicense(String license) {
        drivingLicenses.add(license);
    }
}
