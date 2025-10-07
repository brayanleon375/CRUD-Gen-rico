
import java.util.ArrayList;

public class Pedido {
    public int id;
    private ArrayList<Helado> listaHelados;
    private ArrayList<Malteada> listaMalteadas;
    public int mesa; // Agregado para seguimiento
    public float propina = 0;
    private static int nextId = 1;

    public Pedido(int mesa) {
        this.id = nextId++;
        this.mesa = mesa;
        this.listaHelados = new ArrayList<>();
        this.listaMalteadas = new ArrayList<>();
    }

    // CORRECCIÓN: Ahora llama al calcularPrecio() real de Helado.java
    public float calcularTotal() {
        float total = 0;
        
        for(Helado helado : this.listaHelados){
            total += helado.calcularPrecio(); 
        }
        
        for(Malteada malteada : this.listaMalteadas){
            total += malteada.calcularPrecio();
        }
        
        total += this.propina; // Suma la propina
        return total; 
    }
    
    // Setters
    public void addHelado(Helado producto) {
        this.listaHelados.add(producto);
    }
    public void addMalteada(Malteada producto) {
        this.listaMalteadas.add(producto);
    }
    // ... (Otros Setters y Getters)
}