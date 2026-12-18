public class Principal1 {
    public static void main(String[] args) throws Exception {

        //Forma de instanciar objeto con constructora con parametros
        Punto punto1 = new Punto(5, 0);
        Punto punto2 = new Punto(10, 10);

        //Forma de instanciar objeto sin parametros y con setters
        Punto punto3 = new Punto();
        punto3.setX(-3);
        punto3.setY(7);

        //Se puede poner el objeto directamente porque detecta un metodo toString
        System.out.println("Punto 1: " + punto1);
        System.out.println("Punto 2: " + punto2);
        System.out.println("Punto 3: " + punto3);

        int distanciaP1P2 = punto1.distancia(punto2);
        System.out.println("La distancia entre P1 y P2 es " + distanciaP1P2);
        int distanciaP1P3 = punto1.distancia(punto3);
        System.out.println("La distancia entre P1 y P3 es " + distanciaP1P3);
    }
}
