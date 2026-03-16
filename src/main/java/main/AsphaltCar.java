package main;

public class AsphaltCar extends RallyCar {
    private double downforce;

    public AsphaltCar(String make, String model, int horsepower, double downforce) {
        super(make, model, horsepower);
        this.downforce = downforce;
    }
    /**
     * Gets the downforce of the asphalt car
     */
    public double getDownforce() {
        return this.downforce;
    }

    @Override
    double calculatePerformance() {
        // higher downforce means the car can turn better
        return this.downforce * this.getHorseepower();
    }
}
