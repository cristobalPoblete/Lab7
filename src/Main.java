

public class Main {
    public static void main(String[] args) {
        Sismos gestor = new Sismos();

        System.out.println("PRUEBA DE DATOS");


        System.out.println("Prueba n°1:Ingresando datos correctos.");
try {
    gestor.RegistrarSismo("BioBio","Concepcion",8.1f);
    gestor.RegistrarSismo("Valparaiso","Viña del mar",5.8f);
} catch (SismoInvalidoExcepcion e) {
    System.out.println("ERROR: "+ e.getMessage());
}

        System.out.println("////////////////////////////////////////////////////////");

        System.out.println("Prueba 2: Ingreso con magnitud Erronea");
        try {
            gestor.RegistrarSismo("Metropolitana","Santiago","Seis punto cuatro");
        } catch (SismoInvalidoExcepcion e) {
            System.out.println("ERROR: "+ e.getMessage());
        }

        System.out.println("////////////////////////////////////////////////////////");

        System.out.println("Prueba 3: Ingreso de region erronea");
        try {
            gestor.RegistrarSismo(15,"Arica",9.1f);
        }  catch (SismoInvalidoExcepcion e) {
            System.out.println("ERROR: "+ e.getMessage());
        }

        System.out.println("////////////////////////////////////////////////////////");

        System.out.println("Prueba 4: Ingreso de epicentro erroneo");
        try {
            gestor.RegistrarSismo("Ñuble",1,4.7f);
        } catch (SismoInvalidoExcepcion e) {
            System.out.println("ERROR: "+ e.getMessage());
        }

        gestor.MostrarRegistros();




    }
}
