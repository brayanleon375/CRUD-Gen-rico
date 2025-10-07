
import java.util.ArrayList;

public class Helado implements EntidadCRUD {
    public int id; 
    public String nombre; 
    public float precio;
    private float precioTopping;
    private ArrayList<String> sabores;
    private ArrayList<String> toppings;
    private int tipo;
    private static int nextId = 1; 

    public Helado(String nombre, float precio, ArrayList<String> sabores, int tipo){
        this.id = nextId++;
        this.nombre = nombre;
        this.precio = precio;
        this.sabores = sabores;
        this.tipo = tipo; // Usado para helado grande, pequeño, etc.
        this.toppings = new ArrayList<>();
        this.precioTopping = 500; 
    }

    // Métodos requeridos por EntidadCRUD
    @Override
    public int getId() {
        return this.id;
    }

    @Override
    public String toString() {
        return String.format("Helado ID %d: %s de %s | Toppings: %d | Total: $%.2f", 
            this.id, this.nombre, this.sabores.get(0), this.toppings.size(), this.calcularPrecio());
    }

    // Métodos de clase
    public float calcularPrecio() {
        float precioTotal = this.precio;
        int nroToppings = this.toppings.size();
        precioTotal += (this.precioTopping * nroToppings);
        return precioTotal;
    }

}