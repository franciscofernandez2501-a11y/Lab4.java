public class Mascota {
    //Atributos
    protected String nombre;
    protected int edad;

    //Constructor
    public Mascota(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    //Metodo 1
    public void hacerSonido() {
        System.out.println("aaaaaaaa");
    }

    //Metodo 2
    public void MostrarInfo() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Edad: " + this.edad);
    }
}