package main;
import java.util.Comparator;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        ChampionshipManager manager = ChampionshipManager.getInstance();

        RallyCar gravelCar = new GravelCar("Toyota", "Yaris", 380);
        RallyCar asphaltCar = new AsphaltCar("Hyundai", "i20", 380);

        Driver ogier = new Driver("Sébastien Ogier", "France", gravelCar);
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", gravelCar);
        Driver tanak = new Driver("Ott Tänak", "Estonia", asphaltCar);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", asphaltCar);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        RallyRaceResult race1 = new RallyRaceResult("Rally Finland (Jyväskylä)");

        race1.recordResult(ogier, 1);
        race1.recordResult(tanak, 2);
        race1.recordResult(rovanpera, 3);
        race1.recordResult(neuville, 4);

        manager.addRaceResult(race1);

        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally (Monaco)");

        race2.recordResult(rovanpera, 1);
        race2.recordResult(neuville, 2);
        race2.recordResult(ogier, 3);
        race2.recordResult(tanak, 4);

        manager.addRaceResult(race2);

        System.out.println("===== CHAMPIONSHIP STANDINGS =====");

        manager.getDrivers()
                .stream()
                .sorted(Comparator.comparingInt(Driver::getTotalPoints).reversed())
                .forEachOrdered(new java.util.function.Consumer<Driver>() {

                    int position = 1;

                    @Override
                    public void accept(Driver d) {

                        System.out.println(position++ + ". "
                                + d.getName() + " ("
                                + d.getCountry() + "): "
                                + d.getTotalPoints() + " points");
                    }
                });

        System.out.println("\n===== CHAMPIONSHIP LEADER =====");

        Driver leader = manager.getLeader();

        System.out.println(leader.getName()
                + " with "
                + leader.getTotalPoints()
                + " points");

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");

        System.out.println("Total Drivers: " + manager.getDrivers().size());

        System.out.println("Total Races: "
                + ChampionshipStatistics.totalRaces(manager.getRaces()));

        System.out.printf("Average Points Per Driver: %.2f\n",
                ChampionshipStatistics.averagePoints(manager.getDrivers()));

        System.out.println("Most Successful Country: "
                + ChampionshipStatistics.mostSuccessfulCountry(manager.getDrivers()));

        System.out.println("Total Championship Points: "
                + manager.getTotalChampionshipPoints());

        System.out.println("\n===== RACE RESULTS =====");

        for (RaceResult race : manager.getRaces()) {

            System.out.println("Race: " + race.getRaceName());

            int position = 1;

            for (Map.Entry<Driver, Integer> entry : race.getResults().entrySet()) {

                System.out.println("Position "
                        + position++
                        + ": "
                        + entry.getKey().getName()
                        + " - "
                        + entry.getValue()
                        + " points");
            }
        }

        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");

        System.out.println("Gravel Car Performance: "
                + gravelCar.calculatePerformance());

        System.out.println("Asphalt Car Performance: "
                + asphaltCar.calculatePerformance());
    }
}