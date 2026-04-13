public class Sedan extends Vehicle implements Automobile {

    Sedan() {
        super("Sedan", 0);
    }

    // OVERRIDING (Vehicle)
    @Override
    void accelerate() {
        speed += 8;
        System.out.println(type + " speed: " + speed + " km/h");
    }

    @Override
    void stop() {
        speed = 0;
        System.out.println(type + " stopped. Speed: " + speed);
    }

    @Override
    void gas() {
        System.out.println(type + " uses petrol or hybrid fuel");
    }

    // INTERFACE (Automobile)
    public void licensePlate() {
        System.out.println("ABC-123");
    }

    public void brand() {
        System.out.println("Toyota");
    }

    public void model() {
        System.out.println("Corolla");
    }

    public void color() {
        System.out.println("Black");
    }

    // OVERLOADING (important requirement)
    void accelerate(int extraSpeed) {
        speed += extraSpeed;
        System.out.println(type + " boosted speed: " + speed + " km/h");
    }
}