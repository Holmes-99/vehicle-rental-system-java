package ass2_1231279_1;


class Vehicle {
    private String type;
    private String registrationNumber;
    private String brand;
    private double rentalRatePerDay;
    private boolean available;

    public Vehicle(String type, String registrationNumber, String brand, double rentalRatePerDay, boolean available) {
        this.type = type;
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentalRatePerDay = rentalRatePerDay;
        this.available = available;
    }

    public String getType() {
        return type;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getBrand() {
        return brand;
    }

    public double getRentalRatePerDay() {
        return rentalRatePerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void printInfo() {
        System.out.println(type + " (Registration: " + registrationNumber + "), " + brand + " - $" + rentalRatePerDay + "/day");
    }
}