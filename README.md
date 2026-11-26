Crea la clase Vehiculo con los atributos marca, modelo y anio declarados protected, y un constructor que los inicialice. 

• Coche extiende Vehiculo y añade numeroPuertas. 

• Moto extiende Vehiculo y añade cilindrada. 

• Cada subclase tiene un constructor que llama a super(...). 

• Cada clase tiene su mostrarInformacion(); las subclases reutilizan la de la superclase con super.mostrarInformacion(). 

• En Vehiculo añade el método public final String descripcionCorta(), que devuelve la marca y el modelo. Intenta sobrescribirlo en Coche, anota el error de compilación y explica qué impide final en un método. Borra después el intento. 

Clase de prueba: TestVehiculo. Crea un coche y una moto y muestra ambos. 
