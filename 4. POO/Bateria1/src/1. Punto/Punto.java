public class Punto {

    //--- ATRIBUTOS ---
    // Los tipos de datos siempre seran privados
    private int x;
    private int y;


    //--- CONSTRUCTORAS ---

    //Constructora vacia
    public Punto (){

    }

    //Constructora con parametros
    public Punto (int x, int y){
        this.x = x;
        this.y = y;
    }


    //--- GETTERS Y SETTERS ---
    //click derecho -> source actions -> generate getters y setters

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setXY(int x, int y){
        this.x = x;
        this.y = y;
    }


    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }


    //--- METODOS ---

    //El metodo que lo escribe siempre tiene que llamarse toString
    //La clase principal lo reconoce automaticamente
    //Util para cuando toquemos interfaz grafico
    public String toString(){
        String aux = "(" + this.x + ", " + this.y + ")";
        return aux;
    }

    public void imprime(){
        System.out.println("(" + this.x + ", " + this.y + ")");
    }

    public void desplaza(int dx, int dy){
        this.x += dx;
        this.y += dy;
    }

    public int distancia(Punto p){
        int n1, n2, res1, res2;
        n1 = p.getX() - this.x;
        n2 = p.getY() - this.y;

        res1 = Math.powExact(n1, 2) + Math.powExact(n2, 2);
        res2 = (int)Math.sqrt(res1);

        return res2;
    }
}
