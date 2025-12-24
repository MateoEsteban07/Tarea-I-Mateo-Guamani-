public class App {
    public static void main(String[] args) {

        spider Araña = new spider("Viuda Negra", 1, "Negro con Rojo");

        System.out.println("Nombre: " + Araña.nombre);
        System.out.println("Color: " + Araña.color);


        Araña.crearTela();
        Araña.comerPresa();
    }
}
