public class Bus extends Vehicle {

    Bus() {
        super("Bus", 0);
    }

    @Override
    void accelerate() {
        speed = speed + 5;
        System.out.println(type + " speed: " + speed + " km/h");
    }

    @Override
    void stop() {
        speed = 0;
        System.out.println(type + " stopped. New Speed: " + speed + " km/h");
    }

    @Override
    void gas() {
        System.out.println(type + " uses diesel and is refilled when needed");
    }
}