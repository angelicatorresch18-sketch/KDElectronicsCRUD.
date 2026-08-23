/*
 */
package com.kdelectronics.dao;
import com.kdelectronics.conexion.Conexion;
import com.kdelectronics.model.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Hp ProBook
 */
public class ProductoDAO {
 // 1. CREAR (Insertar un nuevo producto)
    public boolean registrarProducto(Producto p) {
        String sql = "INSERT INTO producto (codigo, nombre, descripcion, precio_base, precio_venta, categoria, cantidad_disponible, estado) VALUES (?, ?, ?, ?, ?, ?, ?, 1)";
        try (Connection con = Conexion.conectar();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setString(1, p.getCodigo());
            pst.setString(2, p.getNombre());
            pst.setString(3, p.getDescripcion());
            pst.setDouble(4, p.getPrecioBase());
            pst.setDouble(5, p.getPrecioVenta());
            pst.setString(6, p.getCategoria());
            pst.setInt(7, p.getCantidadDisponible());
            
            pst.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al registrar producto: " + e.getMessage());
            return false;
        }
    }

    // 2. LEER (Consultar todos los productos activos, estado = 1)
    public List<Producto> listarProductos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM producto WHERE estado = 1";
        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                Producto p = new Producto(
                    rs.getString("codigo"),
                    rs.getString("nombre"),
                    rs.getString("descripcion"),
                    rs.getDouble("precio_base"),
                    rs.getDouble("precio_venta"),
                    rs.getString("categoria"),
                    rs.getInt("cantidad_disponible"),
                    rs.getInt("estado")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar productos: " + e.getMessage());
        }
        return lista;
    }

    // 3. ACTUALIZAR (Modifica datos respetando el código inmóvil)
    public boolean actualizarProducto(Producto p) {
        String sql = "UPDATE producto SET nombre = ?, descripcion = ?, precio_base = ?, precio_venta = ?, categoria = ?, cantidad_disponible = ? WHERE codigo = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setString(1, p.getNombre());
            pst.setString(2, p.getDescripcion());
            pst.setDouble(3, p.getPrecioBase());
            pst.setDouble(4, p.getPrecioVenta());
            pst.setString(5, p.getCategoria());
            pst.setInt(6, p.getCantidadDisponible());
            pst.setString(7, p.getCodigo()); // El código identifica el registro pero no se modifica
            
            pst.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }

    // 4. ELIMINACIÓN LÓGICA (Cambia el estado a 0 en vez de borrar de la BD)
    public boolean eliminarLogicoProducto(String codigo) {
        String sql = "UPDATE producto SET estado = 0 WHERE codigo = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setString(1, codigo);
            pst.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error en eliminación lógica: " + e.getMessage());
            return false;
        }
    }
}   

