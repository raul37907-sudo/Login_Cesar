package logica;

import java.sql.Connection;
import java.sql.PreparedStatement;

import persistencia.ConexionMySql;

public class GestorUsuario {

	public static void insertUsuarios (String nombre, String paterno, String materno, String fecNaci,
			                           String correo, int idApp, int idRol, String password ) {
		try {
			Connection conn =ConexionMySql.getInstancia().getConnection();
			String sql = "INSERT INTO usuario(nombre, apellido_paterno, apellido_materno, " +
						"fecha_nacimiento, e_mail,estatus_activo,id_app, id_rol,pass) "+
						"VALUES (?,?,?,?,?,?,?,?,?) ";
			
					PreparedStatement ps = conn.prepareStatement(sql);
			int pos=1;
			ps.setString (pos++, nombre);
			ps.setString (pos++, paterno);
			ps.setString (pos++, materno);
			ps.setDate   (pos++, java.sql.Date.valueOf(fecNaci));
			ps.setString (pos++, correo);
			ps.setBoolean(pos++,true);
			ps.setInt    (pos++, 1);
			ps.setInt    (pos++, 1);
			ps.setString (pos++, password);
			ps.executeUpdate();
			System.out.println("✅ Registro de usuario insertado con exito ");
		} catch (Exception e) {
			System.err.println("❌ Error al  insertar usuario " + e.getMessage());
		}
	
	}

}
