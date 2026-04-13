public class Motorcycle extends Vehicle {

    Motorcycle() {
        super("Motorcycle", 0);
    }

    @Override
    void accelerate() {
        speed = speed + 15;
        System.out.println(type + " speed: " + speed + " km/h");
    }

    @Override
    void stop() {
        speed = 0;
        System.out.println(type + " stopped. Speed: " + speed + " km/h");
    }

    @Override
    void gas() {
        System.out.println(type + " uses petrol for operation");
    }
}
