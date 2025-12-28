public class Car extends Vehicle implements Servicable {
    private int numberOfDoors;

    public Car(String model, int year, double basePrice, int numberOfDoors) {
        super(model, year, basePrice);
        this.numberOfDoors = numberOfDoors;
    }

    public double calculateInsuranceFee() {
        return basePrice * 0.05;
    }

    public void performService() {
        System.out.println("Car service done");
    }

    public int getServiceIntervalKm() {
        return 15000;
    }

    public String toString() {
        return super.toString() + " doors=" + numberOfDoors;
    }
}
