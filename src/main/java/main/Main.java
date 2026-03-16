package main;

import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main
{
    public static void main( String[] args ) {
        
        ChampionshipManager.getInstance();
        Scanner scanner = new Scanner(System.in);
        Boolean exit = false;

        System.out.println("Welcome to the Rally Championship Manager!");

        while(exit != true) {
            System.out.println("What is your choice of action?");
            System.out.println("1. Add a contestant\n2. See standings\n3. See current Leader\n4. Detailed Statistics\n5. Start a race\n6. Exit");
            try {
                int selection = Integer.parseInt(scanner.nextLine());

                switch (selection) {
                    // Adds a driver to the championship
                    case 1:
                        System.out.println("What is the drivers name?");
                        String name = scanner.nextLine();

                        System.out.println("What country are they from?");
                        String country = scanner.nextLine();

                        System.out.println("what kind of car do they drive?\n1. Asphalt 2. Gravel");
                        int carSelection = Integer.parseInt(scanner.nextLine());

                        System.out.println("Who is the maker?");
                        String maker = scanner.nextLine();

                        System.out.println("What model is it?");
                        String model = scanner.nextLine();

                        System.out.println("Whats its horsepower?");
                        int horsepower = Integer.parseInt(scanner.nextLine());
                        
                        switch (carSelection) {
                            case 1:

                                System.out.println("Whats its maximum downforce?");
                                double downforce = Double.parseDouble(scanner.nextLine());

                                AsphaltCar asphaltCar = new AsphaltCar(maker, model, horsepower, downforce);

                                Driver asphaltDriver = new Driver(name, country, horsepower, asphaltCar);
                                
                                ChampionshipManager.getInstance().registerDriver(asphaltDriver);
                                break;

                            case 2:

                                System.out.println("Whats its maximum suspension travel distance?");
                                double suspensionTravel = Double.parseDouble(scanner.nextLine());

                                GravelCar gravelCar = new GravelCar(maker, model, horsepower, suspensionTravel);

                                Driver gravelDriver = new Driver(name, country, horsepower, gravelCar);

                                ChampionshipManager.getInstance().registerDriver(gravelDriver);
                                break;
                        
                            default:
                                break;
                        }
                        System.out.println("Driver added successfully");
                        break;
                    // displays current standings
                    case 2:
                        List<Driver> drivers = ChampionshipManager.getInstance().getDriverStandings();
                        for(Driver driver : drivers) {
                            System.out.println(driver);
                        }
                        break;
                    // Displays the current Leader in standings
                    case 3:
                        Driver leader = ChampionshipManager.getLeadingDriver();
                        String leadingDriver = String.format("%s with %d points.",leader.getName(), leader.getPoints());
                        System.out.println(leadingDriver);
                        break;
                    // shows a detailed view of all statistics
                    case 4:
                        String totalDrivers = String.format("Total Drivers %d", ChampionshipManager.getInstance().getTotalDrivers());
                        String totalRaces = String.format("Total Races %d", ChampionshipManager.getInstance().getTotalRaces());
                        String averagePoints = String.format("Average points per driver: %.2f", ChampionshipStatistics.calculateAveragePointsPerDriver(ChampionshipManager.getInstance().getDriverStandings()));
                        String bestCountry = String.format("Most successful country : %s", ChampionshipStatistics.findMostSuccessfulCountry(ChampionshipManager.getInstance().getDriverStandings()));
                        String totalPoints = String.format("Total Championship points %d", ChampionshipManager.getTotalChampionshipPoints());
                        
                        System.out.println(totalDrivers);
                        System.out.println(totalRaces);
                        System.out.println(averagePoints);
                        System.out.println(bestCountry);
                        System.out.println(totalPoints);
                        break;
                    // start and conduct a race
                    case 5:
                        System.out.println("Where is the race?");
                        String raceLocation = scanner.nextLine();

                        System.out.println("Whats the name of the race?");
                        String raceName = scanner.nextLine();

                        RallyRaceResult raceResult = new RallyRaceResult(raceName, raceLocation);

                        List<Driver> raceDrivers = ChampionshipManager.getInstance().getDriverStandings();

                        Collections.shuffle(raceDrivers);

                        int pointsToGive = 25;

                        for (int i = 0; i < raceDrivers.size(); i++) {
                            Driver driver = raceDrivers.get(i);
                            int position = i + 1;
                            
                            raceResult.recordResult(driver, position, pointsToGive);

                            if(pointsToGive != 0) {
                            pointsToGive -= 5;
                            }
                        }

                        ChampionshipManager.getInstance().addRaceResult(raceResult);

                        System.out.println("Successfully added race result.\n");

                        System.out.println("==== RACE RESULTS ====");
                        List<Driver> raceParticipants = raceResult.getResults();

                        for(Driver driver : raceParticipants) {
                            System.out.println(driver);
                        }
                        System.out.println("");
                        break;

                    case 7:
                        System.out.println("Thanks for playing!");
                        exit = true;
                        break;
                
                    default:
                        System.out.println("Invalid selection, try again.");
                        break;
                }

            } catch (NumberFormatException e ) {
                System.out.println("Error making selection, try again.");
            }
        }
        scanner.close();
    }
}
