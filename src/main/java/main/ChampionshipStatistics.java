package main;

import java.util.HashMap;
import java.util.List;

public class ChampionshipStatistics {
    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        int totalPoints = ChampionshipManager.getTotalChampionshipPoints();

        double averagePoints = (double) totalPoints / (double) drivers.size();

        return averagePoints;
    }

    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        HashMap<String, Integer> countries = new HashMap<String, Integer>();
        
        for(Driver driver : drivers) {
            String country = driver.getCountry();
            int points = driver.getPoints();

            if(countries.containsKey(country)) {
                int totalPoints = countries.get(country);
                countries.put(country, totalPoints + points);
            } else {
                countries.put(country, points);
            }
        }
        int highestPoints = -1;
        String bestCountry = "";
        for(String country : countries.keySet()) {
            if(countries.get(country) > highestPoints) {
                highestPoints = countries.get(country);
                bestCountry = country;
            }
        }
        return bestCountry;
    }

    public static int getTotalRacesHeld() {
        return ChampionshipManager.getInstance().getTotalRaces();
    }
}
