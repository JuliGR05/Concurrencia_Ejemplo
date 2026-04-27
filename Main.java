public class Main {
    public static void main(String[] args) {

        //Parking parking = new ParkingSemaphore(3);
        //Parking parking = new ParkingSync(3);
        Parking parking = new ParkingAtomic(3);

        for (int i = 1; i <= 10; i++) {
            Thread t = new Thread(new Carro("Carro " + i, parking));
            t.start();
        }
    }
}