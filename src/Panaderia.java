void main() {
    Mostrador mostrador = new Mostrador();

    Panadero panadero = new Panadero(mostrador);
    Cliente cliente = new Cliente(mostrador);

    panadero.start();
    cliente.start();
}
