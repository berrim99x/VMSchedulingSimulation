package main.simulation;

public class MainSimulation {

    public static void main(String[] args) {

        System.out.println("=== مقارنة خوارزميات جدولة VM ===");

        SimulationRunner.run("TimeShared");
        SimulationRunner.run("SpaceShared");
    }
}