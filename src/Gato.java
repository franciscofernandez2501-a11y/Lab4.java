class Gato extends Mascota {
    //Atributos
    private boolean esDeInterior;

    //Constructor
    public Gato(String nombre, int edad, boolean esDeInterior) {
        super(nombre, edad);
        this.esDeInterior = esDeInterior;
    }

    //Metodo hacer sonido
    public void hacerSonido() {
        System.out.println("miau miau");
    }

    //Metodo mostrar info
    public void MostrarInfo() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Edad: " + this.edad);
        System.out.println("¿Es de interior?: " + this.esDeInterior);
    }
}