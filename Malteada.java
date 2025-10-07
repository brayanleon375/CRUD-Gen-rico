// Archivo: Malteada.java

import java.util.ArrayList;

public class Malteada implements EntidadCRUD {
    public int id; 
    private float precioBase; 
    private float cargoLecheEspecial; 
    private String saborBase;
    private String tipoLeche;
    private ArrayList<String> toppings;
    private static int nextId = 1;

    // Constructor (adaptado de tu código)
    public Malteada(float precioBase, String saborBase, String tipoLeche) {
        this.id = nextId++;
        this.precioBase = precioBase;
        this.saborBase = saborBase;
        this.tipoLeche = tipoLeche;
        this.toppings = new ArrayList<>();

        // Define el cargo extra por leche, solo si no es entera (1200 en tu código)
        if (tipoLeche.equalsIgnoreCase("Entera")) {
             this.cargoLecheEspecial = 0;
        } else {
             this.cargoLecheEspecial = 1200; 
        }
    }
    
    // Métodos requeridos por EntidadCRUD
    @Override
    public int getId() {
        return this.id;
    }

    @Override
    public String toString() {
        // Usa el precio final para el listado
        return String.format("Malteada ID %d: Sabor: %s | Leche: %s | Total: $%.2f",
            this.id, this.saborBase, this.tipoLeche, this.calcularPrecio());
    }

    // Métodos de clase
    public float calcularPrecio() {
        float precioTopping = 600; // Asumido de tu código
        int nroToppings = this.toppings.size();
        float precioTotal = this.precioBase + this.cargoLecheEspecial + (precioTopping * nroToppings);
        return precioTotal;
    }

    // ... (Mantén tus Setters y Getters existentes)
}