public class Moto extends Vehiculo {
    private int cilidrada;

    public Moto(String marca, String modelo, int anio, int cilidrada) {
        super(marca, modelo, anio);
        this.cilidrada = cilidrada;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Cilidrada: " + this.cilidrada);
    }
}
