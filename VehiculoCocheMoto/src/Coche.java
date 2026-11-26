public class Coche extends Vehiculo{
    private int numeroPuerta;

    public Coche(String marca, String modelo, int anio, int numeroPuerta) {
        super(marca, modelo, anio);
        this.numeroPuerta=numeroPuerta;
    }

    public int getNumeroPuerta() {
        return numeroPuerta;
    }

    public void setNumeroPuerta(int numeroPuerta) {
        this.numeroPuerta = numeroPuerta;
    }


    @Override
    public String toString() {
        return "Coche{" +
                "numeroPuerta=" + numeroPuerta +
                '}';
    }

    //Metodo
    public void mostrarInformacion(){
        System.out.println("Clase coche");
        super.mostrarInformacion();
        System.out.println("Numero de puertas: "+numeroPuerta);
    }

}
