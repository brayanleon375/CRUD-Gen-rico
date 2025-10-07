

import java.util.ArrayList;

public class Toppings implements EntidadCRUD {
    private ArrayList<String> ingredientes; 
    private int id; 
    private float precio;
    private String nombre;
    private static int nextId = 1;

    public Toppings(String nombre, float precio, ArrayList<String> ingredientes){
        this.id = nextId++;
        this.nombre = nombre;
        this.precio = precio;
        this.ingredientes = ingredientes;
    }

    // Métodos requeridos por EntidadCRUD
    @Override
    public int getId() {
        return this.id;
    }

    @Override
    public String toString() {
        return String.format("Topping ID %d: %s | Precio: $%.2f", this.id, this.nombre, this.precio);
    }
    
    // ... (Mantén tus Setters y Getters existentes)
}