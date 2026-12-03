
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

// Sistema de gestion de inventarios
public class Main {

    static Scanner entrada = new Scanner(System.in);
    static ArrayList<Producto> inventario = new ArrayList<>();

    static final String ARCHIVO = "inventario.dat";

    public static void main(String[] args) {

        cargarInventario();

        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE GESTION DE INVENTARIOS =====");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar inventario");
            System.out.println("3. Calcular valor del inventario");
            System.out.println("4. Productos que necesitan reposicion");
            System.out.println("5. Actualizar existencias");
            System.out.println("6. Editar nombre de producto");
            System.out.println("7. Salir");

            opcion = leerEntero("Selecciona una opcion: ");

            switch (opcion) {
                case 1:
                    registrarProducto();
                    break;

                case 2:
                    mostrarInventario();
                    break;

                case 3:
                    calcularValorInventario();
                    break;

                case 4:
                    mostrarReposicion();
                    break;

                case 5:
                    actualizarExistencias();
                    break;

                case 6:
                    editarNombreProducto();
                    break;

                case 7:
                    guardarInventario();
                    System.out.println("Inventario guardado. Hasta pronto.");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 7);
    }

    // Leer numeros enteros
    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(entrada.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero entero valido.");
            }
        }
    }

    // Leer precios
    public static double leerDecimal(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                double valor = Double.parseDouble(entrada.nextLine());

                if (valor < 0) {
                    System.out.println("El valor no puede ser negativo.");
                    continue;
                }

                return valor;

            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero valido.");
            }
        }
    }

    // Registrar productos
    public static void registrarProducto() {

        System.out.println("\nTIPO DE PRODUCTO");
        System.out.println("1. Electronico");
        System.out.println("2. Alimento");
        System.out.println("3. Ropa");

        int tipo = leerEntero("Selecciona: ");

        if (tipo < 1 || tipo > 3) {
            System.out.println("Tipo de producto no valido.");
            return;
        }

        System.out.print("Codigo: ");
        String codigo = entrada.nextLine().trim();

        if (codigo.isEmpty()) {
            System.out.println("El codigo no puede estar vacio.");
            return;
        }

        for (Producto p : inventario) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                System.out.println("Ese codigo ya existe.");
                return;
            }
        }

        System.out.print("Nombre: ");
        String nombre = entrada.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacio.");
            return;
        }

        double precio = leerDecimal("Precio: ");
        int cantidad = leerEntero("Cantidad: ");

        if (cantidad < 0) {
            System.out.println("La cantidad no puede ser negativa.");
            return;
        }

        Producto producto = null;

        try {
            switch (tipo) {

                case 1:
                    int garantia = leerEntero("Meses de garantia: ");

                    if (garantia < 0) {
                        System.out.println("La garantia no puede ser negativa.");
                        return;
                    }

                    producto = new Electronico(
                        codigo, nombre, precio, cantidad, garantia
                    );
                    break;

                case 2:
                    System.out.print("Fecha de caducidad (AAAA-MM-DD): ");
                    LocalDate fecha = LocalDate.parse(entrada.nextLine());

                    producto = new Alimento(
                        codigo, nombre, precio, cantidad, fecha
                    );
                    break;

                case 3:
                    System.out.print("Talla: ");
                    String talla = entrada.nextLine();

                    System.out.print("Material: ");
                    String material = entrada.nextLine();

                    producto = new Ropa(
                        codigo, nombre, precio, cantidad, talla, material
                    );
                    break;
            }

            inventario.add(producto);
            guardarInventario();

            System.out.println("Producto registrado correctamente.");

        } catch (Exception e) {
            System.out.println("No se pudo registrar el producto.");
            System.out.println("Verifica los datos ingresados: " + e.getMessage());
        }
    }

    // Mostrar inventario
    public static void mostrarInventario() {

        if (inventario.isEmpty()) {
            System.out.println("El inventario esta vacio.");
            return;
        }

        System.out.println("\n===== INVENTARIO COMPLETO =====");

        for (Producto producto : inventario) {
            System.out.println(producto);
            System.out.println("--------------------------------");
        }
    }

    // Calcular valor total
    public static void calcularValorInventario() {

        double total = 0;

        for (Producto producto : inventario) {
            total += producto.calcularValor();
        }

        System.out.println("Valor total del inventario: $" + total);
    }

    // Mostrar productos que necesitan reposicion
    public static void mostrarReposicion() {

        boolean encontrado = false;

        System.out.println("\n===== PRODUCTOS PARA REPOSICION =====");

        for (Producto producto : inventario) {

            if (producto.necesitaReposicion()) {
                System.out.println(producto);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No hay productos que necesiten reposicion.");
        }
    }

    // Actualizar existencias
    public static void actualizarExistencias() {

        System.out.print("Codigo del producto: ");
        String codigo = entrada.nextLine().trim();

        for (Producto producto : inventario) {

            if (producto.getCodigo().equalsIgnoreCase(codigo)) {

                int cantidad = leerEntero("Nueva cantidad: ");

                if (cantidad < 0) {
                    System.out.println("La cantidad no puede ser negativa.");
                    return;
                }

                producto.setCantidad(cantidad);
                guardarInventario();

                System.out.println("Existencias actualizadas correctamente.");
                return;
            }
        }

        System.out.println("Producto no encontrado.");
    }

    // Editar nombre de producto
    public static void editarNombreProducto() {

        System.out.print("Codigo del producto: ");
        String codigo = entrada.nextLine().trim();

        for (Producto producto : inventario) {

            if (producto.getCodigo().equalsIgnoreCase(codigo)) {

                System.out.println("Nombre actual: " + producto.getNombre());

                System.out.print("Nuevo nombre: ");
                String nuevoNombre = entrada.nextLine().trim();

                if (nuevoNombre.isEmpty()) {
                    System.out.println("El nombre no puede estar vacio.");
                    return;
                }

                producto.setNombre(nuevoNombre);
                guardarInventario();

                System.out.println("Nombre actualizado correctamente.");
                return;
            }
        }

        System.out.println("Producto no encontrado.");
    }

    // Guardar inventario permanentemente
    public static void guardarInventario() {

        try (ObjectOutputStream salida = new ObjectOutputStream(
                new FileOutputStream(ARCHIVO))) {

            salida.writeObject(inventario);

        } catch (IOException e) {
            System.out.println("Error al guardar inventario: " + e.getMessage());
        }
    }

    // Recuperar inventario al iniciar
    @SuppressWarnings("unchecked")
    public static void cargarInventario() {

        File archivo = new File(ARCHIVO);

        if (!archivo.exists()) {
            System.out.println("Iniciando inventario nuevo.");
            return;
        }

        try (ObjectInputStream entradaArchivo = new ObjectInputStream(
                new FileInputStream(archivo))) {

            inventario = (ArrayList<Producto>) entradaArchivo.readObject();

            System.out.println("Inventario recuperado correctamente.");
            System.out.println("Productos registrados: " + inventario.size());

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al recuperar inventario: " + e.getMessage());
        }
    }
}
