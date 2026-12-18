public class Persona {

    private int nDNI;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private int edad;


    public Persona() {
    }

    public Persona(int nDNI, String nombre, String apellido1, String apellido2, int edad) {
        this.nDNI = nDNI;
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.edad = edad;
    }

    public int getnDNI() {
        return nDNI;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido1() {
        return apellido1;
    }

    public String getApellido2() {
        return apellido2;
    }

    public int getEdad() {
        return edad;
    }

    public void setnDNI(int nDNI) {
        this.nDNI = nDNI;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido1(String apellido1) {
        this.apellido1 = apellido1;
    }

    public void setApellido2(String apellido2) {
        this.apellido2 = apellido2;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }


    public String toString(){
        return "Nombre: " + this.nombre + this.apellido1 + this.apellido2 +
        ", DNI: " + this.nDNI + ", Edad: " + this.edad + " años.";
    }

    public void imprime(){
        System.out.println("Nombre: " + this.nombre + " " + this.apellido1 + " " + this.apellido2);
        System.out.println("DNI: " + this.nDNI);
        System.out.println("Edad: " + edad + " años");
    }

    public boolean esMayorEdad(){
        return this.edad >= 18;
    }

    public boolean esJubilado(){
        return this.edad >= 65;
    }

    public int diferenciaEdad(Persona p){
        return this.edad - p.getEdad();
    }
}
