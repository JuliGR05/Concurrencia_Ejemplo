import java.util.concurrent.Semaphore; //(paquete concurrencia)

public class ParkingSemaphore implements Parking { // Case es tipo Parking que usa el método entrar
    private Semaphore sem; // Semáforo declarado

    //Constructor
    public ParkingSemaphore(int capacidad) { 
        sem = new Semaphore(capacidad); //Nro de espacios y permisos
    }

    @Override
    public void entrar(String carro) {
        try {
            System.out.println(carro + " intenta entrar");
            sem.acquire(); //Revisa si hay permisos disponibles

            System.out.println(carro + " estacionado");
            Thread.sleep(1000); //Tiempo de uso del recurso

            System.out.println(carro + " sale");
            sem.release(); //Devuelve permiso al semáforo

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}