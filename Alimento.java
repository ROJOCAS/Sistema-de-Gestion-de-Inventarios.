
import java.time.LocalDate;

public class Alimento extends Producto {

    private final LocalDate fechaCaducidad;

    // Constructor
    public Alimento(String codigo, String nombre, double precio,
                    int cantidad, LocalDate fechaCaducidad) {

        super(codigo, nombre, precio, cantidad);
        this.fechaCaducidad = fechaCaducidad;
    }

    // Obtener fecha de caducidad
    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }

    // Definir categoria
    @Override
    public String obtenerCategoria() {
        return "Alimento";
    }

    // Verificar si esta caducado
    public boolean estaCaducado() {
        return fechaCaducidad.isBefore(LocalDate.now());
    }

    // Mostrar informacion
    @Override
    public String toString() {
        return "Categoria: " + obtenerCategoria()
                + " | Codigo: " + codigo
                + " | Nombre: " + nombre
                + " | Precio: $" + precio
                + " | Cantidad: " + cantidad
                + " | Caducidad: " + fechaCaducidad;
    }
}
