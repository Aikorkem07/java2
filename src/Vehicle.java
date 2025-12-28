public abstract class Vehicle {
    protected int id;
    protected static int idGen = 1;
    protected String model;
    protected int year;
    protected double basePrice;

    public Vehicle(String model, int year, double basePrice) {
        this.id = idGen++;
        setModel(model);
        setYear(year);
        setBasePrice(basePrice);
    }

    public int getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setModel(String model) {
        if (model == null || model.isEmpty())
            throw new IllegalArgumentException();
        this.model = model;
    }

    public void setYear(int year) {
        if (year < 1886 || year > 2100)
            throw new IllegalArgumentException();
        this.year = year;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice <= 0)
            throw new IllegalArgumentException();
        this.basePrice = basePrice;
    }

    public int getAge(int currentYear) {
        return currentYear - year;
    }

    public abstract double calculateInsuranceFee();

    @Override
    public String toString() {
        return id + " " + model + " " + year + " " + basePrice;
    }
}

