package main;

public class Driver {
    private String name;
    private String country;
    private int points;
    private RallyCar car;

    public Driver(String name, String country, int points, RallyCar car) {
        this.name = name;
        this.country = country;
        this.points = points;
        this.car = car;
    }

    public String getName() {
        return this.name;
    }

    public String getCountry() {
        return this.country;
    }

    public int getPoints() {
        return this.points;
    }

    public RallyCar getCar() {
        return this.car;
    }
    
    public void setCar(RallyCar car) {
        this.car = car;
    }

    public void addPoints(int points) {
        this.points += points;
    }

    // added my own toString
    @Override
    public String toString() {
        return String.format("%s (%s): %d", this.name, this.country, this.points);
    }
}
