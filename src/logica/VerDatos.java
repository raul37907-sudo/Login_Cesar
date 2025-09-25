package logica;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class VerDatos {
	
	public static void verDatosGenerales  () {
		List<Usuario> listUsuarios = new ArrayList<>();
		
		String url = "jdbc:mysql://localhost/login_cesar";
		String usuario ="root";
		String password = "";
		
		try {
			Connection conexion = DriverManager.getConnection(url,usuario,password);
			Statement  stmt = conexion.createStatement();
			String consulta = "SELECT * FROM usuario ";
			ResultSet rs = stmt.executeQuery(consulta);
			
			System.out.println("LOS DATOS DE LA  TABLA USUARIO  SON  \n");
			while (rs.next()) {
				Usuario user = new Usuario();
				user.setId(rs.getInt("id_usuario")); 
				user.setNombre(rs.getString("nombre")); 
				user.setPaterno(rs.getString("apellido_paterno")); 
				user.setMaterno(rs.getString("apellido_materno")); 				
				user.setFecNaci(rs.getDate("fecha_nacimiento")); 
				user.setCorreo(rs.getString("e_mail")); 
				user.setEstatus(rs.getInt("estatus_activo")); 
				user.setApp(rs.getInt("id_app")); 
				user.setRol(rs.getInt("id_rol")); 
				listUsuarios.add(user);
			}
			SalidasDeDatos.mostrarUsuarios(listUsuarios);
			
		} catch( Exception e) {
			System.out.println(" No es posible generar  el  acceso  de forma correcta " + e.getMessage());
	}
}
	

	
	
}
 