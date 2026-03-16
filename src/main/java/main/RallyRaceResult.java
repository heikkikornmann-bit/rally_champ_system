package main;

import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class RallyRaceResult implements RaceResult {
    private String raceName;
    private String location;
    private Map<Driver, Integer> results;

    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
        this.results = new HashMap<Driver,Integer>();
    }

    public String getRaceName() {
        return this.raceName;
    }

    public String getLocation() {
        return this.location;
    }

    @Override
    public void recordResult(Driver driver, int position, int points) {
        results.put(driver, position);
        driver.addPoints(points);
    }

    @Override
    public int getDriverPoints(Driver driver) {
        return driver.getPoints();
    }

    @Override
    public List<Driver> getResults() {
        // returning all the results from the drivers in the race
        return new ArrayList<Driver>(results.keySet());
    }
}
