package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class GestorClave {

	public static int insertarClaveObtenerId (String ClaveCifrada) {
		int idClave = -1;
		try {
			Connection conn = ConexionMySql.getInstancia().getConnection();
			String sql = "INSERT INTO Clave (clave) VALUES(?)";
			PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS); 
			ps.setString(1, ClaveCifrada);
			ps.executeUpdate();
			
			ResultSet rs = ps.getGeneratedKeys();
			if (rs.next()) {
				idClave = rs.getInt(1);			
			}
		}catch (Exception e) {
			System.err.println("❌ Error al insertar  la clave " + e.getMessage());
		}
		return idClave;
	}
	
}
