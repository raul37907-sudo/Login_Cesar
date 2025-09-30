package gerente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import logica.SalidasDeDatos;
import logica.Usuario;
import persistencia.ConexionMySql;

public class buscaGerente {
	static Connection conexion = ConexionMySql.getInstancia().getConnection();

	public static void busquedaInteligenteGerente () {
		Scanner entrada = new Scanner(System.in);
		buscar(entrada);
	}

	public static void buscar(Scanner entrada) {

		List<Usuario> listGerentesrEncontrados = new ArrayList<>();
		System.out.println("""
				Ingresa el  dato con  el  que  quieres comenzar  tu  busqueda
				Nombre
				Apellido
				Correo
				""");
		String busqueda = entrada.next();

		if (busqueda.contains("@")) {
			Usuario user = busquedaPorCorreo(busqueda);
			if (user != null)
				listGerentesrEncontrados.add(user);
		} else {
			listGerentesrEncontrados = buscarUsuariosNomOApellidos(busqueda);
		}

		if (listGerentesrEncontrados.isEmpty()) {
			System.out.println("--> NO  SE ENCONTRARON CONINCIDENCIAS ...");
		} else {
			SalidasDeDatos.mostrarUsuarios(listGerentesrEncontrados);
		}

	}

	public static List<Usuario> buscarUsuariosNomOApellidos(String nombreOApellido) {
		List<Usuario> ListUsuarios = new ArrayList<>();
		String sql = "SELECT * FROM Gerente WHERE nombre LIKE ? OR paterno LIKE ? OR materno LIKE ?";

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
			System.out.println("Error en la busqueda. noim apellidos" + e.getMessage());
		}
		return ListUsuarios;
	}
	
private static Usuario busquedaPorCorreo(String buscarCorreo) {
		
		String sql = "SELECT * FROM Gerente WHERE mail  = ?";
		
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
    usuario.setId(rs.getInt("id_gerente"));
    usuario.setNombre(rs.getString("nombre"));
    usuario.setPaterno(rs.getString("paterno"));
    usuario.setMaterno(rs.getString("materno"));
    usuario.setFecNaci(rs.getDate("fec_naci"));
    usuario.setCorreo(rs.getString("mail"));
    usuario.setEstatus(rs.getInt("estatus_activo"));
    return usuario;
}


}
