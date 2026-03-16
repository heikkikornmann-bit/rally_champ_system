package main;

public abstract class RallyCar {
    private String make;
    private String model;
    private int horsepower;

    public RallyCar(String make, String model, int horsepower) {
        this.make = make;
        this.model = model;
        this.horsepower = horsepower;
    }

    public String getMake() {
        return this.make;
    }

    public String getModel() {
        return this.model;
    }

    public int getHorseepower() {
        return this.horsepower;
    }

    /**
     * calculates the performance of the car
     */
    abstract double calculatePerformance();
}
