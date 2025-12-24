import java.util.ArrayList;
import java.util.List;

public class torax implements IMovimiento {
    private hilera Hileras;
    private List<pata> pataizq; 
    private List<pata> patader; 

    public torax() {
        this.Hileras = new hilera(); 
        this.pataizq = new ArrayList<>();
        this.patader = new ArrayList<>();

        
        for (int i = 0; i < 4; i++) {
            pataizq.add(new pata());
            patader.add(new pata());
        }
    }

    public void producirSeda() {
        System.out.println(Hileras.tela());
    }

    @Override
    public boolean mover() {
        System.out.println("Tórax coordinando patas...");
        return true;
    }
}