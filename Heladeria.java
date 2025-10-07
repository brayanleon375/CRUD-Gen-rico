
import java.util.ArrayList;

public class Heladeria implements EntidadCRUD {
    public int id;
    private String direccion;
    
    // Listas de recursos
    private ArrayList<Helado> listaHeladosDisponibles;
    private ArrayList<Malteada> listaMalteadasDisponibles;
    private ArrayList<Pedido> listaPedidos;
    private ArrayList<Toppings> listaToppings;
    
    // NUEVOS ATRIBUTOS: Los gestores genéricos
    private CRUDGenerico<Helado> gestorHelados;
    private CRUDGenerico<Malteada> gestorMalteadas;
    private CRUDGenerico<Toppings> gestorToppings;
    
    // Constructor de clase
    public Heladeria(int id, String direccion){
        this.id = id;
        this.direccion = direccion;
        this.listaHeladosDisponibles = new ArrayList<>();
        this.listaMalteadasDisponibles = new ArrayList<>();
        this.listaPedidos = new ArrayList<>();
        this.listaToppings = new ArrayList<>();
        
        // Inicializar Gestores
        this.gestorHelados = new CRUDGenerico<>(this.listaHeladosDisponibles);
        this.gestorMalteadas = new CRUDGenerico<>(this.listaMalteadasDisponibles);
        this.gestorToppings = new CRUDGenerico<>(this.listaToppings);
    }
    
    // Setters
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    // Getters de Gestores para acceso externo
    public CRUDGenerico<Helado> getGestorHelados() {
        return gestorHelados;
    }
    public CRUDGenerico<Malteada> getGestorMalteadas() {
        return gestorMalteadas;
    }
    public CRUDGenerico<Toppings> getGestorToppings() {
        return gestorToppings;
    }

    // Métodos requeridos por EntidadCRUD
    @Override // Toma el ID de para cada tipo de CRUD
    public int getId() {
        return this.id;
    }

    @Override // Permite imprimir informacion relevante de la sucursal, Helado, malteada y toppings
    public String toString() {
        return String.format("Sucursal ID %d: %s | Helados: %d, Malteadas: %d, Toppings: %d", 
            this.id, this.direccion, 
            this.listaHeladosDisponibles.size(), 
            this.listaMalteadasDisponibles.size(), 
            this.listaToppings.size());
    }

    // Otros métodos
    public void addListaPedidos(Pedido pedido) {
        this.listaPedidos.add(pedido);
    }
    // Mantener getListaPedidos para el CRUD de pedidos
    public ArrayList<Pedido> getListaPedidos() {
        return this.listaPedidos;
    }
}