
public class Electronico extends Producto {

    // Atributo exclusivo de productos electronicos
    private final int mesesGarantia;

    // Constructor
    public Electronico(String codigo, String nombre, double precio,
                       int cantidad, int mesesGarantia) {

        super(codigo, nombre, precio, cantidad);
        this.mesesGarantia = mesesGarantia;
    }

    // Obtener meses de garantia
    public int getMesesGarantia() {
        return mesesGarantia;
    }

    // Definir categoria
    @Override
    public String obtenerCategoria() {
        return "Electronico";
    }

    // Mostrar informacion del producto
    @Override
    public String toString() {
        return "Categoria: " + obtenerCategoria()
                + " | Codigo: " + codigo
                + " | Nombre: " + nombre
                + " | Precio: $" + precio
                + " | Cantidad: " + cantidad
                + " | Garantia: " + mesesGarantia + " meses";
    }
}
