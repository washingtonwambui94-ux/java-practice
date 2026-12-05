import java.util.Scanner;

public class Car {
    private String make, model;
    private int year;
    private double mpg;
    private String color;

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getMpg() {
        return mpg;
    }

    public String getColor() {
        return color;
    }

    public void setMake(String make) {
        if (make.length() > 4 && make.length() < 50)
            this.make = make;
        else{
            System.out.println("Invalid make!");
            System.out.println("No such cars in our inventory!");
            System.exit(0);}
    }

    public void setModel(String model) {
        if (model.length() > 5 && model.length() < 40)
            this.model = model;
        else {
            System.out.println("Vehicle model doesn't exist!");
            System.out.println("No such models in our inventory!");
            System.exit(0);
        }
    }

    public void setYear(int year) {
        if (year >= 1900 && year <= 2027) {
            this.year = year;
        } else {
            System.out.println("Invalid Year!");
            System.exit(0);
        }
    }

    public void setMpg(double mpg) {
        this.mpg = mpg;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void moveForward() {
    }

    public void moveBackward() {
    }

    public void moveLeft() {
    }

    public void moveRight() {
    }

    public void honk() {
    }

    public double calculateDistance(double fuel) {
        double distance = fuel * mpg;
        return distance;
    }

    public static void main(String[] args) {
        double distance = 0;
        double fuelInTank = 0;
        // double fuelInTank1 = 0;
        Scanner scanner = new Scanner(System.in);

        Car myCar = new Car(); // This line instantiates the new Car object called myCar
        // myCar.make = "Subaru"; // Use dot notation to provide values for our instance
        // myCar.model = "Outback"; // Use dot notation to provide values for our
        // instance
        myCar.year = 2017; // Use dot notation to provide values for our instance
        myCar.mpg = 28.0; // Use dot notation to provide values for our instance
        myCar.color = "Black"; // Use dot notation to provide values for our instance

        System.out.print("Enter car make: ");
        String make = scanner.nextLine();
        myCar.setMake(make);

        System.out.print("Enter car model: ");
        String model = scanner.nextLine();
        myCar.setModel(model);

        System.out.print("Enter fuel remaining in tank: ");
        fuelInTank = scanner.nextDouble();
        distance = myCar.calculateDistance(fuelInTank);
        System.out.println("The car can travel " + distance + " miles");

        System.out.print("My car: ");
        System.out.println(myCar.getMake());
        System.out.println(myCar.getModel());
        System.out.println(myCar.getYear());
        System.out.println(myCar.getColor());
        System.out.println(myCar.getMpg());
        /*
         * myCar.setMake("Ford");
         * myCar.setModel("Mustang");
         * myCar.setYear(2018);
         * myCar.setMpg(55.7);
         * myCar.setColor("Red");
         * 
         * System.out.print("Enter fuel remaining in tank: ");
         * fuelInTank1 = scanner.nextDouble();
         * double distance1 = myCar.calculateDistance(fuelInTank1);
         * System.out.println("The car can travel " + distance1 + " miles");
         * System.out.print("My car: ");
         * System.out.println(myCar.getMake());
         * System.out.println(myCar.getModel());
         * System.out.println(myCar.getYear());
         * System.out.println(myCar.getColor());
         * System.out.println(myCar.getMpg());
         * 
         * myCar.setYear(2015);
         */

    }

}