public class Carro implements Runnable {
    private String nombre;
    private Parking parking;

    public Carro(String nombre, Parking parking) {
        this.nombre = nombre;
        this.parking = parking;
    }

    @Override
    public void run() {
        parking.entrar(nombre);
    }
}