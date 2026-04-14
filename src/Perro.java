class Perro extends Mascota {
    //Atributos
    private String raza;

    //Constructor
    public Perro(String nombre, int edad,  String raza) {
        super(nombre, edad);
        this.raza = raza;

    }

    //Metodo sonido perro
    public void hacerSonido() {
        System.out.println("guau guau");
    }

    //Metodo mostrar info
    public void MostrarInfo() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Edad: " + this.edad);
        System.out.println("Raza: " + this.raza);
    }
}