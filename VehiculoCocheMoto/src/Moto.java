public class Moto extends Vehiculo {
    private int cilindrada;

    //Constructor
    public Moto(String marca, String modelo, int anio, int cilindrada) {
        super(marca, modelo, anio);
        this.cilindrada = cilindrada;
    }

    //Getter y Setter
    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    //Metodo
    @Override
    public void mostrarInformacion() {
        System.out.println("Clase Moto");
        super.mostrarInformacion();
    }
}
