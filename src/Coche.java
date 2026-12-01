public class Coche extends Vehiculo {
    private int numeroPuertas;

    public Coche(String marca, String modelo, int anio, int numeroPuertas) {
        super(marca, modelo, anio);
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Numero Puertas: " + this.numeroPuertas);
    }

    /*
    final impide sobresescritura

    @Override
    public final String descripcionCorta(){
        return super.descripcionCorta();
    }
    */
}
