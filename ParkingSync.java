public class ParkingSync implements Parking {
    private int espacios;

    public ParkingSync(int capacidad) {
        this.espacios = capacidad;
    }

    @Override
    public synchronized void entrar(String carro) { //lock para dejar entra solo 1 carro
        try {
            while (espacios == 0) {
                wait(); //duerme el hilo
            }

            espacios--;
            System.out.println(carro + " estacionado");

            Thread.sleep(1000);

            espacios++;
            System.out.println(carro + " sale");

            notify(); //despierta el hilo

        } catch (InterruptedException e) {
            e.printStackTrace(); //encontrar erroes para interrupción inesperada
        }
    }
}