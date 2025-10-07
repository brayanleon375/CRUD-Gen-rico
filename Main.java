// Archivo: Main.java

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    
    // El objeto Heladeria central que contendrá todos los productos
    public static Heladeria sucursal;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // 1. Inicializar la única Heladeria (Sucursal 1, Dirección Principal)
        sucursal = new Heladeria(1, "Avenida Principal 123");
        
        // 2. Carga inicial de datos (Opcional, para testing)
        // La lista HeladosDisponibles ahora está en sucursal.getGestorHelados().getListaRecursos()
        sucursal.getGestorHelados().crear(new Helado("Pequeño", 3000f, new ArrayList<>(List.of("Chocolate")), 1));
        sucursal.getGestorMalteadas().crear(new Malteada(7500f, "Vainilla", "Entera"));
        sucursal.getGestorToppings().crear(new Toppings("Chispas", 500f, new ArrayList<>(List.of("Azúcar"))));


        int opcion;
        do {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. CRUD Helados");
            System.out.println("2. CRUD Malteadas");
            System.out.println("3. CRUD Toppings");
            System.out.println("4. Ver sucursal");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir nueva línea
            } else {
                System.out.println(" Entrada no válida. Ingrese un número.");
                scanner.nextLine();
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    // Ahora la llamada es limpia y delega la gestión a Helpers
                    Helpers.gestionarRecursos(sucursal, scanner, "Helados"); 
                    break;
                case 2:
                    Helpers.gestionarRecursos(sucursal, scanner, "Malteadas");
                    break;
                case 3:
                    Helpers.gestionarRecursos(sucursal, scanner, "Toppings");
                    break;
                case 4:
                    System.out.println(sucursal.toString());
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no reconocida.");
            }

        } while (opcion != 5);
        
        scanner.close();
    }

    // Función para crear un Helado 
    public static Helado crearHeladoInteractivo(Scanner scanner) {
        System.out.println("Ingrese datos para el nuevo Helado:");
        
        // Simulación simplificada de interacción
        System.out.print("Nombre/Tipo (ej: Mediano): ");
        String nombre = scanner.nextLine();
        
        System.out.print("Precio base: ");
        float precio = scanner.nextFloat();
        scanner.nextLine(); // Consumir
        
        // Tipo: Se deja un valor fijo simplificad
        int tipo = 1; 

        // Sabores 
        System.out.print("Sabor principal: ");
        String sabor = scanner.nextLine();
        ArrayList<String> sabores = new ArrayList<>(List.of(sabor));
        
        //selección de toppings se hace después de crear el objeto
        
        return new Helado(nombre, precio, sabores, tipo);
    }

    // crear una Malteada
    public static Malteada crearMalteadaInteractiva(Scanner scanner) {
        System.out.println("Ingrese datos para la nueva Malteada:");
        
        System.out.print("Precio base: ");
        float precioBase = scanner.nextFloat();
        scanner.nextLine(); 
        
        System.out.print("Sabor base: ");
        String saborBase = scanner.nextLine();
        
        // Tipo de leche 
        System.out.print("Tipo de leche (Entera/Deslactosada/Almendra): ");
        String tipoLeche = scanner.nextLine();
        
        return new Malteada(precioBase, saborBase, tipoLeche);
    }
    


}