package logica;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import persistencia.ConexionMySql;

public class Busqueda { // con el patrón DAO DATA ACCES OBJECT

	static Connection conexion = ConexionMySql.getInstancia().getConnection();

	public static void busquedaInteligente () {
		Scanner entrada = new Scanner(System.in);
		buscar(entrada);
	}

	public static void buscar(Scanner entrada) {

		List<Usuario> listUserEncontrados = new ArrayList<>();
		System.out.println("""
				Ingresa el  dato con  el  que  quieres comenzar  tu  busqueda
				Nombre
				Apellido
				Rol
				Correo
				""");
		String busqueda = entrada.next();

		if (busqueda.contains("@")) {
			Usuario user = busquedaPorCorreo(busqueda);
			if (user != null)
				listUserEncontrados.add(user);
		} else if (BusquedaValidarRol.validarRol(busqueda)) {
			listUserEncontrados = (List<Usuario>) BusquedaValidarRol.busquedasPorRol(busqueda);
		} else {
			listUserEncontrados = buscarUsuariosNomOApellidos(busqueda);
		}

		if (listUserEncontrados.isEmpty()) {
			System.out.println("--> NO  SE ENCONTRARON CONINCIDENCIAS ...");
		} else {
			SalidasDeDatos.mostrarUsuarios(listUserEncontrados);
		}

	}

	public static List<Usuario> buscarUsuariosNomOApellidos(String nombreOApellido) {
		List<Usuario> ListUsuarios = new ArrayList<>();
		String sql = "SELECT * FROM usuario WHERE nombre LIKE ? OR  apellido_paterno LIKE ? OR apellido_materno LIKE ?";

		try (PreparedStatement ps = conexion.prepareStatement(sql)) {
			String patron = "%" + nombreOApellido.trim() + "%";
			int pos = 1;
			ps.setString(pos++, patron);
			ps.setString(pos++, patron);
			ps.setString(pos++, patron);

			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				ListUsuarios.add(mapearUsuario(rs));
			}
			rs.close();

		} catch (Exception e) {
			System.out.println("Error en la busqueda." + e.getMessage());
		}
		return ListUsuarios;
	}
	
private static Usuario busquedaPorCorreo(String buscarCorreo) {
		
		String sql = "SELECT * FROM usuario WHERE e_mail  = ?";
		
		try {
			PreparedStatement ps = conexion.prepareStatement(sql);
			ps.setString(1, buscarCorreo.trim());
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				return mapearUsuario(rs);
			}
			rs.close();
		} catch (Exception e) {
			System.out.println("Error en busqueda por correo " + e.getMessage());	
		}

		return null;

	}

	// 🧩 Método auxiliar para mapear ResultSet a objeto Usuario
	public static Usuario mapearUsuario(ResultSet rs) throws SQLException {

		Usuario usuario = new Usuario();
	    usuario.setId(rs.getInt("id_usuario"));
	    usuario.setNombre(rs.getString("nombre"));
	    usuario.setPaterno(rs.getString("apellido_paterno"));
	    usuario.setMaterno(rs.getString("apellido_materno"));
	    usuario.setCorreo(rs.getString("e_mail"));
	    usuario.setFecNaci(rs.getDate("fecha_nacimiento"));
	    usuario.setEstatus(rs.getInt("estatus_activo"));
	    usuario.setApp(rs.getInt("id_app"));
	    usuario.setRol(rs.getInt("id_rol"));
	    return usuario;
	}

	
}
