import java.util.ArrayList;

class Mostrador {
    private ArrayList<String> cesta = new ArrayList<>();
    private final int CAPACIDAD_MAXIMA = 3;

    // MÉTODO DEL PRODUCTOR (Panadero)
    public synchronized void hornear(String pan) {
        // Si la cesta está llena, espera
        while (cesta.size() == CAPACIDAD_MAXIMA) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Añade el pan
        cesta.add(pan);
        System.out.println("El panadero ha horneado: " + pan);

        // Avisar a los consumidores
        notifyAll();
    }

    // MÉTODO DEL CONSUMIDOR (Cliente)
    public synchronized String comprar() {
        // Si la cesta está vacía, espera
        while (cesta.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Coge el primer pan
        String pan = cesta.remove(0);
        System.out.println("El cliente ha comprado: " + pan);

        // Avisar al productor
        notifyAll();

        return pan;
    }
}