
class Vehicle {
    String regNo, brand;
    double rent;

    // Default constructor
    Vehicle() {
        System.out.println("Vehicle constructor");
        regNo = "Not Given";
        brand = "Unknown";
        rent = 0;
    }

    // Parameterized constructor
    Vehicle(String r, String b, double rent) {
        System.out.println("Vehicle parameterized constructor");
        regNo = r;
        brand = b;
        this.rent = rent;
    }

    // Copy constructor
    Vehicle(Vehicle v) {
        System.out.println("Vehicle copy constructor");
        regNo = v.regNo;
        brand = v.brand;
        rent = v.rent;
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    // Default constructor
    Car() {
        super();
        System.out.println("Car constructor");
        seats = 4;
        ac = false;
    }

    // Parameterized constructor
    Car(String r, String b, double rent, int seats, boolean ac) {
        super(r, b, rent);
        System.out.println("Car parameterized constructor");
        this.seats = seats;
        this.ac = ac;
    }

    // Copy constructor
    Car(Car c) {
        super(c);
        System.out.println("Car copy constructor");
        seats = c.seats;
        ac = c.ac;
    }

    double calculateRent(int days) {
        double total = rent * days;

        if (ac) {
            total = total + total * 10 / 100;
        }

        return total;
    }

    void display() {
        System.out.println(regNo + " " + brand);
        System.out.println("Rent: " + rent);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class vehicle {
    public static void main(String[] args) {

        Car c1 = new Car("TN01", "Toyota", 2000, 5, true);

        System.out.println("\nOriginal Car:");
        c1.display();

        // Placeholder car
        Car c2 = new Car();

        // Copy car
        Car c3 = new Car(c1);

        System.out.println("\nRent for 3 days: " + c1.calculateRent(3));
    }
}