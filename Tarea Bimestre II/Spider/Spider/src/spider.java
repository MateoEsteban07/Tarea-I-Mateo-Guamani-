public class spider {
    public String nombre;
    public int edad;
    public String color;

    private cabeza Cabeza;
    private torax Torax;

    public spider(String nombre, int edad, String color) {
        this.nombre = nombre;
        this.edad = edad;
        this.color = color;
        this.Cabeza = new cabeza();
        this.Torax = new torax();
    }

    public boolean crearTela() {
        System.out.println(nombre + " está creando tela");
        Torax.producirSeda();
        return true;
    }

    public void comerPresa() {
        System.out.println(nombre + " está comiendo su presa");
        System.out.println(Cabeza.picadura());
        System.out.println(Cabeza.inyectarVeneno());
        System.out.println("Presa digerida");
    }
}