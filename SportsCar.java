public class SportsCar extends Vehicle implements Automobile {

    SportsCar() {
        super("SportsCar", 0);
    }

    @Override
    void accelerate() {
        speed += 20;
        System.out.println(type + " speed: " + speed + " km/h");
    }

    @Override
    void stop() {
        speed = 0;
        System.out.println(type + " stopped instantly. Speed: " + speed);
    }

    @Override
    void gas() {
        System.out.println(type + " uses premium fuel");
    }

    public void licensePlate() {
        System.out.println("SPORT-999");
    }

    public void brand() {
        System.out.println("Ferrari");
    }

    public void model() {
        System.out.println("488 GTB");
    }

    public void color() {
        System.out.println("Red");
    }

    // OVERLOADING
    void accelerate(int extraSpeed) {
        speed += extraSpeed;
        System.out.println(type + " boosted to extreme speed: " + speed + " km/h");
    }
}