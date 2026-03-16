package main;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Collections;

public class ChampionshipManager {
    private static ChampionshipManager instance;
    private List<Driver> drivers;
    private List<RallyRaceResult> races;
    private static int totalDrivers = 0;
    private static int totalRaces = 0;

    private ChampionshipManager() {
        drivers = new ArrayList<>();
        races = new ArrayList<>();
    }

    public static ChampionshipManager getInstance() {
        if(instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    // adding an extra getter for totalRaces
    public int getTotalRaces() {
        return totalRaces;
    }

    // adding an extra getter for totalDrivers
    public int getTotalDrivers() {
        return totalDrivers;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
        totalDrivers++;
    }

    public void addRaceResult(RallyRaceResult result) {
        races.add(result);
        totalRaces++;
    }

    public List<Driver> getDriverStandings() {
        Collections.sort(getInstance().drivers, Comparator.comparing(Driver::getPoints).reversed());
        return getInstance().drivers;
    }

    public static Driver getLeadingDriver() {
        Driver leader = getInstance().drivers.get(0);

        for(Driver driver : getInstance().drivers) {
            if(leader.getPoints() < driver.getPoints()) {
                leader = driver;
            }
        }
        return leader;
    }

    public static int getTotalChampionshipPoints() {
        int totalPoints = 0;

        for(Driver driver : getInstance().drivers) {
            totalPoints += driver.getPoints();
        }
        return totalPoints;
    }
}
