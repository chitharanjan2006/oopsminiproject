// MODULE 1: Object-Oriented Programming Concepts
// Classes, Objects, Methods, Encapsulation, etc.

public class Module1 {
    private String name;
    private double distance;
    private double fuel;

    public Module1(String name, double distance, double fuel) {
        this.name = name;
        this.distance = distance;
        this.fuel = fuel;
    }

    public double calculateEfficiency() {
        return distance / fuel;
    }

    public String getName() { return name; }
    public double getDistance() { return distance; }
    public double getFuel() { return fuel; }
}