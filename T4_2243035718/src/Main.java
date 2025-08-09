import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        //Empleado 1: Empleado
     Empleado empleado1 = new Empleado("A", "Saul Perez", 12345, "PEOS470913C8");
     System.out.println(empleado1.generarRecibo(20, 100));
     System.out.println("\n");

        //Empleado 2: Administrativo
     Administrativo empleado2 = new Administrativo("B", "Ana Zamudio", 1011, "ZAHA780204SC3", "admin1@azc.uam.mx" );
     System.out.println(empleado2.generarRecibo(25, 775));
     System.out.println("\n");

        //Empleado 3: Programador
     ArrayList<String> lenguajes = new ArrayList<>();
     lenguajes.add("Java");
     lenguajes.add("C++");
     lenguajes.add("Python");
     Programador empleado3 = new Programador("AAA", "Juan Sanches", 9999, "SARJ58062KA", lenguajes);
     System.out.println(empleado3.generarRecibo(30, 800));
     System.out.println("\n");

        //Empleado 4: Consultor
     Consultor empleado4 = new Consultor("WWE", "Malcom Morales", 99100, "MMSC4365JI", "automatizacion de pruebas");
     System.out.println(empleado4.generarRecibo(13, 309));
     System.out.println("\n");

        //Empleado 5: Personal de Soporte
     Soporte empleado5 = new Soporte("NXT", "Eduardo Gonzales", 3968, "EGPM36985UM", 72041055);
     System.out.println(empleado5.generarRecibo(18, 550));
    }
}