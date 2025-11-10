// MODULE 3: Generics and Multi-threaded Programming

public class Module3<T extends Module1> implements Runnable {
    private T car;

    public Module3(T car) {
        this.car = car;
    }

    @Override
    public void run() {
        double eff = car.calculateEfficiency();
        System.out.println("Background calculation: " + car.getName() + " = " + eff + " km/L");
        Module2.saveResult(car.getName(), eff);
    }
}