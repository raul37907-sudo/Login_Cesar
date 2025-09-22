package persistencia;   // establece una  instancia unica (sigleton)

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMySql {  /* clase usando  Sigleton crea una  unica  instancia accesible globalmente ,  solo
		crea una  conexion  durante  toda la ejecucion, evita  errores multiples de conexiones abiertas 
	 controla su propia creacion */
	private static ConexionMySql instancia;
	private Connection conexion;
	
	private final String URL = "jdbc:mysql://localhost/login_cesar";
	private final String USER = "root";
	private final String LOGIN = "";
	
	private  ConexionMySql (){
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conexion = DriverManager.getConnection(URL,USER,LOGIN);////////////////
			System.out.println("✅ Conexion Establecida Exitosamente");
			
		} catch (ClassNotFoundException | SQLException e) {
			System.out.println(" ❌ ERROR EN  LA  CONEXION A LA BASE DE DATOS " + e.getMessage());
		}
	}
	
	//metodo publico para  crear  la instancia 
	public static ConexionMySql getInstancia() {
		if (instancia == null) {
			instancia = new ConexionMySql();
		}
		return instancia;
	}
	
	// metodO para ESTABLECER  L A CONEXIÓN 
    public Connection getConnection() {
    	return conexion;
    }
}
