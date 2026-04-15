class Cliente extends Thread {
    private Mostrador mostrador;

    public Cliente(Mostrador mostrador) {
        this.mostrador = mostrador;
    }

    @Override
    public void run() {
        String pan = "";

        while (!pan.equals("FIN")) {
            pan = mostrador.comprar();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}