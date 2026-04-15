class Panadero extends Thread {
    private Mostrador mostrador;

    public Panadero(Mostrador mostrador) {
        this.mostrador = mostrador;
    }

    @Override
    public void run() {
        String[] panes = {"Barra", "Integral", "Centeno", "Molde", "Baguette", "FIN"};

        for (String pan : panes) {
            mostrador.hornear(pan);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}