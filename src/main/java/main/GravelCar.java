package main;

public class GravelCar extends RallyCar {
    private double suspensionTravel;

    public GravelCar(String make, String model, int horsepower, double suspensionTravel) {
        super(make, model, horsepower);
        this.suspensionTravel = suspensionTravel;
    }

    /**
     * get the suspension travel of the gravel car
     */
    public double getSuspensionTravel() {
        return this.suspensionTravel;
    }

    @Override
    public double calculatePerformance() {
        // the bigger the suspension travel is the better the performance will be in rugged terrain
        return this.getHorseepower() * this.suspensionTravel;
    }
}
