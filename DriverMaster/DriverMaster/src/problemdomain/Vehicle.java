package problemdomain;

public abstract class Vehicle {
    protected long carId;
    protected String vehicleType;
    protected String subtype;
    protected int speed;
    protected double fuel;
    protected int seats;
    protected int year;
    protected String drivetrain;
    protected int price;
    protected int quantity;

    public Vehicle(long carId, String vehicleType, String subtype, int speed, double fuel, int seats,
                   int year, String drivetrain, int price, int quantity) {
        this.carId = carId;
        this.vehicleType = vehicleType;
        this.subtype = subtype;
        this.speed = speed;
        this.fuel = fuel;
        this.seats = seats;
        this.year = year;
        this.drivetrain = drivetrain;
        this.price = price;
        this.quantity = quantity;
    }

    public boolean isAvailable() {
        return quantity > 0;
    }

    public void checkout() {
        if (quantity > 0) quantity--;
    }

    public abstract String toDataLine();

    @Override
    public String toString() {
        return "Car ID:\t" + carId +
                "\nVehicle Type:\t" + vehicleType +
                "\nSub Type:\t" + subtype +
                "\nSpeed:\t\t" + speed +
                "\nFuel:\t\t" + fuel +
                "\nNumber of Seats:\t" + seats +
                "\nYear:\t\t" + year +
                "\nDriveTrain:\t\t" + drivetrain +
                "\nPrice:\t\t" + price +
                "\nAvailable:\t\t" + quantity;
    }

    public long getCarId() {
        return carId;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public String getSubtype() {
        return subtype;
    }

    public String getDrivetrain() {
        return drivetrain;
    }

    public int getQuantity() {
        return quantity;
    }
}
