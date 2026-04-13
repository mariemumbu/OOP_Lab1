abstract class Vehicle {
    String type;
    double speed;
    Vehicle( String type, double speed){
        this.type = type;
        this.speed = speed;
    }

    abstract void accelerate ();
    abstract void stop ();
    abstract void gas();

}

