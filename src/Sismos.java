import java.util.ArrayList;

public class Sismos {
        ArrayList<Sismo> ListaSismo;

        public Sismos() {
            ListaSismo = new ArrayList<>();
        }

 public void RegistrarSismo(Object Region, Object Epicentro, Object Magnitud) throws SismoInvalidoExcepcion {
     if (!(Region instanceof String)) {
         throw new SismoInvalidoExcepcion("Error: La Región no es de tipo String.");
     }
     if (!(Epicentro instanceof String)) {
         throw new SismoInvalidoExcepcion("Error: El Epicentro no es de tipo String.");
     }
     if (!(Magnitud instanceof Float)) {
         throw new SismoInvalidoExcepcion("Error: La Magnitud no es de tipo Float.");
     }

            Sismo nuevoSismoCreado = new Sismo((String) Region, (String)Epicentro, (Float)Magnitud);
     ListaSismo.add(nuevoSismoCreado);
     System.out.println("Sismos registrado correctamente.");

 }

public void MostrarRegistros() {
    System.out.println("Registro de Sismos");
    for  (Sismo s: ListaSismo) {
        System.out.println((s.toString()));
    }
}











}
