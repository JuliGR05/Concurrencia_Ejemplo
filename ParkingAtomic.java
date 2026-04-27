import java.util.concurrent.atomic.AtomicInteger; // clase especial de concurrencia sin bloqueo

public class ParkingAtomic implements Parking {
    private AtomicInteger espacios; //objeto que protege el valor 

    //Constructor
    public ParkingAtomic(int capacidad) {
        espacios = new AtomicInteger(capacidad);
    }

    @Override
    public void entrar(String carro) {
        while (true) { //código insiste en entrar (busy waiting)
            int actual = espacios.get();

            if (actual > 0) { //verifica si hay espacio
                if (espacios.compareAndSet(actual, actual - 1)) { //cambia el valor si nadie lo modificó desde su lectura
                    try {
                        System.out.println(carro + " estacionado");
                        Thread.sleep(1000);
                        System.out.println(carro + " sale");
                        espacios.incrementAndGet();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    break;
                }
            }
        }
    }
}