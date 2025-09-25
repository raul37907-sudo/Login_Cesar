package logica;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import persistencia.ConexionMySql;

public class BusquedaValidarRol {
	
	static Connection conexion = ConexionMySql.getInstancia().getConnection();
	
	static boolean validarRol(String busqueda) {
		List<String> roles = obtenerRolesValidos();
	    return roles.contains(busqueda.trim().toLowerCase());
	}    
	
	public static List<String> obtenerRolesValidos() {
	    List<String> roles = new ArrayList<>();
	    String sql = "SELECT tipo_rol FROM rol WHERE tipo_rol IS NOT NULL ";

	    try (PreparedStatement ps = conexion.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {
	        while (rs.next()) {
	            roles.add(rs.getString("tipo_rol").trim().toLowerCase());
	        }
	    } catch (SQLException e) {
	        System.out.println("Error al obtener roles: " + e.getMessage());
	    }

	    return roles;
	}
	

	static List<Usuario>busquedasPorRol(String buscarRol) {
		 List<Usuario> listUsuariosEncontrados = new ArrayList<>();
		    Integer idRol = obtenerIdRol(buscarRol);
		    if (idRol == null) return listUsuariosEncontrados;

		    String sql = "SELECT * FROM usuario WHERE id_rol = ?";
		    try (PreparedStatement ps = conexion.prepareStatement(sql)) {
		        ps.setInt(1, idRol);
		        ResultSet rs = ps.executeQuery();
		        while (rs.next()) {
		            listUsuariosEncontrados.add(Busqueda.mapearUsuario(rs));
		        }
		        rs.close();
		    } catch (Exception e) {
		        System.out.println("Error al buscar usuarios por rol: " + e.getMessage());
		    }

		    return listUsuariosEncontrados;
	}
	
	private static Integer obtenerIdRol(String tipoRol) {
	    String sql = "SELECT id_rol FROM rol WHERE LOWER(tipo_rol) = ?";
	    try (PreparedStatement ps = conexion.prepareStatement(sql)) {
	        ps.setString(1, tipoRol.trim().toLowerCase());
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            return rs.getInt("id_rol");
	        }
	        rs.close();
	    } catch (SQLException e) {
	        System.out.println("Error al obtener id_rol: " + e.getMessage());
	    }
	    return null;
	}

}
