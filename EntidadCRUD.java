// Archivo: EntidadCRUD.java

public interface EntidadCRUD {
    
    /**
     * Devuelve el ID único de la entidad, esencial para la gestión CRUD.
     */
    int getId();
    
    /**
     * Devuelve la representación en texto de la entidad para listados.
     */
    String toString(); 
}