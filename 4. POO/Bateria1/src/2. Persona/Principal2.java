import java.util.Scanner;

public class Principal2 {

    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        System.out.println("Introduzca el nombre de la persona 1: ");
        String nom1 = sc.nextLine();
        System.out.println("Introduzca el primer apellido: ");
        String ap11 = sc.nextLine();
        System.out.println("Introduzca el segundo apellido: ");
        String ap12 = sc.nextLine();
        System.out.println("Introduzca su número de DNI: ");
        int dni1 = sc.nextInt(); sc.nextLine();
        System.out.println("Introduzca su edad: ");
        int edad1 = sc.nextInt(); sc.nextLine();
        Persona p1 = new Persona(dni1, nom1, ap11, ap12, edad1);

        System.out.println("Introduzca el nombre de la persona 2: ");
        String nom2 = sc.nextLine();
        System.out.println("Introduzca el primer apellido: ");
        String ap21 = sc.nextLine();
        System.out.println("Introduzca el segundo apellido: ");
        String ap22 = sc.nextLine();
        System.out.println("Introduzca su número de DNI: ");
        int dni2 = sc.nextInt(); sc.nextLine();
        System.out.println("Introduzca su edad: ");
        int edad2 = sc.nextInt(); sc.nextLine();
        Persona p2 = new Persona(dni2, nom2, ap21, ap22, edad2);

        System.out.println("\nP1: ");
        p1.imprime();
        System.out.println("\nP2: ");
        p2.imprime();

        System.out.println();

        if(p1.esMayorEdad()){
            System.out.println(nom1 + " es mayor de edad.");
        }
        else{
            System.out.println(nom1 + " no es mayor de edad.");
        }

        if(p2.esJubilado()){
            System.out.println(nom2 + " es jubilad@.");
        }
        else{
            System.out.println(nom2 + " no es jubilad@.");
        }

        System.out.println();

        System.out.println(nom1 + " y " + nom2 + " se llevan " + p2.diferenciaEdad(p1) + " años.");
    }
}
