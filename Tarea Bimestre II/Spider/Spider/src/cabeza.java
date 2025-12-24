public class cabeza implements IMovimiento {
    public String picadura() { return "Ataque de mandíbulas"; }
    public String inyectarVeneno() { return "Veneno inyectado"; }
    public String vision() { return "8 ojos buscando presa"; }

    @Override
    public boolean mover() {
        System.out.println("Cabeza rotando");
        return true;
    }
}