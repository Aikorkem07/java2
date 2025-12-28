public class Bus extends Vehicle implements Servicable {
    private int passengerCapacity;

    public Bus(String model, int year, double basePrice, int passengerCapacity) {
        super(model, year, basePrice);
        this.passengerCapacity = passengerCapacity;
    }

    public double calculateInsuranceFee() {
        return basePrice * 0.08;
    }

    public void performService() {
        System.out.println("Bus service done");
    }

    public int getServiceIntervalKm() {
        return 10000;
    }

    public String toString() {
        return super.toString() + " capacity=" + passengerCapacity;
    }
}
