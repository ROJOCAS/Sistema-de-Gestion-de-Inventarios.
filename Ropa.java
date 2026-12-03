
public class Ropa extends Producto {

    private final String talla;
    private final String material;

    // Constructor
    public Ropa(String codigo, String nombre, double precio,
                int cantidad, String talla, String material) {

        super(codigo, nombre, precio, cantidad);
        this.talla = talla;
        this.material = material;
    }

    public String getTalla() {
        return talla;
    }

    public String getMaterial() {
        return material;
    }

    // Definir categoria
    @Override
    public String obtenerCategoria() {
        return "Ropa";
    }

    // Mostrar informacion
    @Override
    public String toString() {
        return "Categoria: " + obtenerCategoria()
                + " | Codigo: " + codigo
                + " | Nombre: " + nombre
                + " | Precio: $" + precio
                + " | Cantidad: " + cantidad
                + " | Talla: " + talla
                + " | Material: " + material;
    }
}
