// Archivo: Helpers.java

import java.util.ArrayList;
import java.util.Scanner;

public class Helpers {

    // Mantener tu método para el CRUD de Heladeria 
    public static ArrayList<Heladeria> crudHeladeria(ArrayList<Heladeria> listaHeladerias, Scanner input) {
        // Usa el CRUD generico para Heladerias
        CRUDGenerico<Heladeria> gestorHeladerias = new CRUDGenerico<>(listaHeladerias);
        

        int opcion = 0; // Asumiendo que obtienes la opcion del menú
        
        switch(opcion) {
            case 1: // Crear
                System.out.println("Crear Heladeria");
                System.out.println("Escriba el ID de la Heladeria: ");
                int id = input.nextInt();
                input.nextLine();
                System.out.println("Escriba la direccion de la Heladeria: ");
                String direccion = input.nextLine();
                Heladeria nuevaHeladeria = new Heladeria(id, direccion);
                gestorHeladerias.crear(nuevaHeladeria); // Usa el CRUD Genérico
                break;
            case 2: // Ver (Listar)
                gestorHeladerias.listar(); // Usa el CRUD Genérico
                break;
            // Case 3 (Editar) y Case 4 (Eliminar) deben implementarse usando gestorHeladerias.buscarPorId() y gestorHeladerias.eliminarPorId()
        }
        return listaHeladerias;
    }
    
    // Gestiona el CRUD para Helados, Malteadas o Toppings
    public static void gestionarRecursos(Heladeria sucursal, Scanner input, String tipo) {
        
        CRUDGenerico<? extends EntidadCRUD> gestor;
        // Asumiendo que tienes la clase Menus
         Menus menuCrud = new Menus(40, '*', '1'); 
         ArrayList<String> opcionesMenu = new ArrayList<>(List.of("Crear", "Ver", "Editar", "Eliminar", "Volver"));

        // 1. ASIGNACIÓN DEL GESTOR
        if (tipo.equals("Helados")) {
            gestor = sucursal.getGestorHelados();
        } else if (tipo.equals("Malteadas")) {
            gestor = sucursal.getGestorMalteadas();
        } else if (tipo.equals("Toppings")) {
            gestor = sucursal.getGestorToppings();
        } else {
            System.out.println("❌ Tipo de recurso no válido.");
            return;
        }

        System.out.println("\n--- Gestión de " + tipo + " ---");
        int opcion = 0; // Reemplazar con la llamada a Menus.createMenu
        
        switch (opcion) {
            case 1: // Crear
                System.out.println("\n--- Creación de " + tipo + " ---");
                if (tipo.equals("Helados")) {
                    Helado nuevoHelado = Main.crearHeladoInteractivo(input);
                    ((CRUDGenerico<Helado>) gestor).crear(nuevoHelado);
                } else if (tipo.equals("Malteadas")) {
                    Malteada nuevaMalteada = Main.crearMalteadaInteractiva(input);
                    ((CRUDGenerico<Malteada>) gestor).crear(nuevaMalteada);
                } 
                // Pendiente: Lógica de crear Toppings
                break;
                
            case 2: // Listar (Ver)
                gestor.listar();
                break;
                
            case 3: // Editar
                System.out.print("Escriba el ID de " + tipo + " a editar: ");
                int idEditar = input.nextInt();
                input.nextLine();
                EntidadCRUD itemAEditar = gestor.buscarPorId(idEditar);
                
                if (itemAEditar != null) {
                    System.out.println("Item encontrado: " + itemAEditar.toString());
                    // Aquí se llamaría a una función Main.editarHeladoInteractivo(itemAEditar, input);
                    System.out.println(" Item listo para editar. Implemente la lógica de edición.");
                } else {
                    System.out.println(" ID no encontrado.");
                }
                break;
                
            case 4: // Eliminar
                System.out.print("Escriba el ID de " + tipo + " a eliminar: ");
                int idEliminar = input.nextInt();
                input.nextLine();
                gestor.eliminarPorId(idEliminar);
                break;
            
            case 5: // Volver
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }
}