public class TestVehiculo {
    static void main(String[] args) {
        Vehiculo[] vehiculos={
                new Vehiculo("Ferrari", "F40", 1987),
                new Moto("Ferrari", "modeloMoto", 1962,125),
                new Coche("Ferrari", "F40", 1987,4)

        };

        for(Vehiculo v:vehiculos){
            v.mostrarInformacion();
            System.out.println(v.descripcionCorta());
            System.out.println("-----");
        }
    }
}
