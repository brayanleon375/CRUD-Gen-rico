
import java.util.ArrayList;

// T extiende EntidadCRUD 
public class CRUDGenerico<T extends EntidadCRUD> { 

    private ArrayList<T> listaRecursos;

    public CRUDGenerico(ArrayList<T> lista) {
        this.listaRecursos = lista;
    }

    // C - Crear
    public void crear(T item) {
        this.listaRecursos.add(item);
        System.out.println("✅ Item agregado. ID: " + item.getId());
    }

    // R - Leer 
    public void listar() {
        if (listaRecursos.isEmpty()) {
            System.out.println(" No hay recursos disponibles.");
            return;
        }
        System.out.println("\n--- Lista de Recursos (" + listaRecursos.size() + ") ---");
        for (T item : listaRecursos) {
            // Llama al toString()
            System.out.println(item.toString()); 
        }
    }

    //  D - Buscar
    public T buscarPorId(int id) {
        for (T item : listaRecursos) {
            if (item.getId() == id) {
                return item; 
            }
        }
        return null; // No encontrado
    }
    
    // D - Eliminar
    public boolean eliminarPorId(int id) {
        T itemAEliminar = this.buscarPorId(id);
        
        if (itemAEliminar != null) {
            this.listaRecursos.remove(itemAEliminar);
            System.out.println(" Recurso ID " + id + " eliminado con éxito.");
            return true;
        } else {
            System.out.println(" Recurso ID " + id + " no encontrado para eliminar.");
            return false;
        }
    }

    public ArrayList<T> getListaRecursos() {
        return listaRecursos;
    }
}