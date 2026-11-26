public class Vehiculo {
    protected String marca;
    protected String modelo;
    protected int anio;

    //Constructor
    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    //Getter y Setter
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    //Metodo
    public void mostrarInformacion(){
        System.out.println("Clase vehiculo");
        System.out.println("Marca: "+marca);
        System.out.println("Modelo: "+modelo);
        System.out.println("Año: "+anio);
    }

    public final String descripcionCorta(){ //Si ponemos FINAL no se puede sobreescribir.
        return "Marca: "+marca+". Modelo: "+modelo+".";
    }
}