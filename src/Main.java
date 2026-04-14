public class Main {
    public static void main(String[] args) {

        //Creacion de objetos
        Perro mascota1 = new Perro("Rex", 2, "San bernardo");
        Gato mascota2 = new Gato("michi", 4, true);

        //Desplegar informacion
        mascota1.hacerSonido();
        mascota1.MostrarInfo();
        System.out.println("------");
        mascota2.hacerSonido();
        mascota2.MostrarInfo();
    }
}
