
import java.io.Serializable;

// Clase abstracta que representa los productos del inventario
public abstract class Producto implements Inventariable, Serializable {

    private static final long serialVersionUID = 1L;

    // Atributos comunes
    protected String codigo;
    protected String nombre;
    protected double precio;
    protected int cantidad;

    // Constructor
    public Producto(String codigo, String nombre, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Obtener codigo
    public String getCodigo() {
        return codigo;
    }

    // Obtener nombre
    public String getNombre() {
        return nombre;
    }

    // Modificar nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Obtener precio
    public double getPrecio() {
        return precio;
    }

    // Modificar precio
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // Obtener cantidad
    public int getCantidad() {
        return cantidad;
    }

    // Modificar cantidad
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    // Calcular valor total del producto
    @Override
    public double calcularValor() {
        return precio * cantidad;
    }

    // Verificar si necesita reposicion
    @Override
    public boolean necesitaReposicion() {
        return cantidad <= 5;
    }

    // Metodo abstracto para obtener categoria
    public abstract String obtenerCategoria();

    // Mostrar informacion del producto
    @Override
    public String toString() {
        return "Categoria: " + obtenerCategoria()
                + " | Codigo: " + codigo
                + " | Nombre: " + nombre
                + " | Precio: $" + precio
                + " | Cantidad: " + cantidad;
    }
}
