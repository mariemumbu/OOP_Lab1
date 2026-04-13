public class Main {

    public static void main(String[] args) {

        Sedan s = new Sedan();

        // OVERRIDING
        s.accelerate();
        s.accelerate();
        s.stop();

        // OVERLOADING
        s.accelerate(30);

        
        s.licensePlate();
        s.brand();
        s.model();
        s.color();

}
}