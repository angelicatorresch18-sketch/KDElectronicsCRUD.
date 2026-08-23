/*
 */
package kdelectronicscrud;

import com.kdelectronics.dao.ProductoDAO;
import com.kdelectronics.model.Producto;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author Hp ProBook
 */
public class KDElectronicsCRUD {
    
public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        ProductoDAO productoDAO = new ProductoDAO();
        int opcion = 0;

        do {
            System.out.println("\n--- GESTIÓN DE INVENTARIO: KD-ELECTRONICS ---");
            System.out.println("1. Registrar nuevo producto");
            System.out.println("2. Listar productos activos");
            System.out.println("3. Actualizar producto (Código Inmóvil)");
            System.out.println("4. Eliminar producto (Eliminación Lógica)");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer

                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese código del producto: ");
                        String codigo = scanner.nextLine();
                        System.out.print("Ingrese nombre: ");
                        String nombre = scanner.nextLine();
                        System.out.print("Ingrese descripción: ");
                        String desc = scanner.nextLine();
                        System.out.print("Ingrese precio base: ");
                        double pBase = scanner.nextDouble();
                        System.out.print("Ingrese precio venta: ");
                        double pVenta = scanner.nextDouble();
                        scanner.nextLine(); // Limpiar buffer
                        System.out.print("Ingrese categoría: ");
                        String cat = scanner.nextLine();
                        System.out.print("Ingrese cantidad disponible: ");
                        int cant = scanner.nextInt();
                        scanner.nextLine();

                        Producto nuevo = new Producto(codigo, nombre, desc, pBase, pVenta, cat, cant, 1);
                        if (productoDAO.registrarProducto(nuevo)) {
                            System.out.println("¡Producto registrado con éxito!");
                        } else {
                            System.out.println("Error al registrar el producto.");
                        }
                        break;

                    case 2:
                        System.out.println("\n--- LISTA DE PRODUCTOS ACTIVOS ---");
                        List<Producto> lista = productoDAO.listarProductos();
                        if (lista.isEmpty()) {
                            System.out.println("No hay productos registrados.");
                        } else {
                            for (Producto p : lista) {
                                System.out.println("Código: " + p.getCodigo() + 
                                                   " | Nombre: " + p.getNombre() + 
                                                   " | Precio Venta: " + p.getPrecioVenta() + 
                                                   " | Stock: " + p.getCantidadDisponible() + 
                                                   " | Categoría: " + p.getCategoria());
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Ingrese el código del producto que desea actualizar: ");
                        String codAct = scanner.nextLine();
                        System.out.print("Nuevo nombre: ");
                        String nomAct = scanner.nextLine();
                        System.out.print("Nueva descripción: ");
                        String descAct = scanner.nextLine();
                        System.out.print("Nuevo precio base: ");
                        double pBaseAct = scanner.nextDouble();
                        System.out.print("Nuevo precio venta: ");
                        double pVentaAct = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Nueva categoría: ");
                        String catAct = scanner.nextLine();
                        System.out.print("Nueva cantidad disponible: ");
                        int cantAct = scanner.nextInt();
                        scanner.nextLine();

                        // Nota: El código se mantiene intacto respetando la regla de negocio (código inmóvil)
                        Producto actualizado = new Producto(codAct, nomAct, descAct, pBaseAct, pVentaAct, catAct, cantAct, 1);
                        if (productoDAO.actualizarProducto(actualizado)) {
                            System.out.println("¡Producto actualizado correctamente (código inmóvil respetado)!");
                        } else {
                            System.out.println("Error al actualizar el producto.");
                        }
                        break;

                    case 4:
                        System.out.print("Ingrese el código del producto a eliminar (lógicamente): ");
                        String codDel = scanner.nextLine();
                        if (productoDAO.eliminarLogicoProducto(codDel)) {
                            System.out.println("¡Eliminación lógica realizada con éxito (estado cambió a 0)!");
                        } else {
                            System.out.println("Error al realizar la eliminación lógica.");
                        }
                        break;

                    case 5:
                        System.out.println("Saliendo del sistema de KD-Electronics. ¡Mucho éxito con tu taller!");
                        break;

                    default:
                        System.out.println("Opción inválida. Intente de nuevo.");
                }
            } else {
                System.out.println("Por favor ingrese un número válido.");
                scanner.next();
            }
        } while (opcion != 5);
        
        scanner.close();
    }
}
