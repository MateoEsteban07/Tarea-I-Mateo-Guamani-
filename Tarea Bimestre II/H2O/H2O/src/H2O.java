import java.util.ArrayList;
import java.util.List;

public class H2O {
    public String formula;
    
    
    private List<Hidrogeno> hidrogenos;
    private Oxigeno oxigeno;

    public H2O() {
        this.formula = "H2O";
        this.hidrogenos = new ArrayList<>();
        
       
        for (int i = 0; i < 2; i++) {
            this.hidrogenos.add(new Hidrogeno());
        }
        
     
        this.oxigeno = new Oxigeno();
    }

public void reccion() {
    System.out.println("Formando " + formula + " usando el átomo de " + oxigeno.simbolo);
}
}