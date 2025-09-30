package gerente;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.time.LocalDate;
import java.time.Period;

import java.util.Scanner;

import logica.CrearUsuariConClave;
import logica.PrincipalLogin;
import logica.ValidarCorreo;

public class CrearGerente {

	static Scanner entrada = new Scanner(System.in);

	public static void newGerente() {

		System.out.println("vamos a crear  un nuevo  gerente \n ");

		String nombre = CrearUsuariConClave.validarSoloLetras(entrada, "🧑 Ingresa tu nombre:");
		String paterno = CrearUsuariConClave.validarSoloLetras(entrada, "🧑 Ingresa tu apellido paterno:");
		String materno = CrearUsuariConClave.validarSoloLetras(entrada, "🧑 Ingresa tu apellido materno:");
		LocalDate fecNaci = CrearUsuariConClave.solicitarFechaValida(entrada, 18); // 18 edad minima para el acceso
		String fechaATipoTexto = fecNaci.toString();// convertir del tipo LocalDate la fecha a string
		Period edad = CrearUsuariConClave.calcularEdadCompleta(fecNaci);
		CrearUsuariConClave.mostrarEdadCompleta(edad);
		String correo = ValidarCorreo.solicitarCorreoValido(entrada);
		String claveCifrada = CrearUsuariConClave.confirmaClave(entrada);
				
		int id_clave = guardarClave( claveCifrada);
		guardarGerente(nombre,paterno,materno,fechaATipoTexto,correo,id_clave);
	}
	
	
	public static void guardarGerente(String nombre, String paterno, String materno, String fecNaci, String correo, int idPass) {
	    String sql = "INSERT INTO Gerente (nombre, paterno, materno, fec_naci, mail, id_pass) VALUES (?, ?, ?, ?, ?, ?)";

	    try (PreparedStatement ps = PrincipalLogin.usoConexion().prepareStatement(sql)) {
	       int  pos = 1;
	    	ps.setString(pos++, nombre);
	        ps.setString(pos++, paterno);
	        ps.setString(pos++, materno);
	        ps.setDate(pos++, Date.valueOf(fecNaci));
	        ps.setString(pos++, correo);
	        ps.setInt(pos++, idPass);
	        ps.executeUpdate();
	        System.out.println("✅ Gerente guardado correctamente.");
	    } catch (SQLException e) {
	        System.err.println("❌ Error al guardar gerente: " + e.getMessage());
	    }
	}
	

	public static int guardarClave(String claveCifrada) {
	    String sql = "INSERT INTO Clave (clave) VALUES (?)";
	    try (PreparedStatement ps = PrincipalLogin.usoConexion().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
	        ps.setString(1, claveCifrada);
	        ps.executeUpdate();

	        ResultSet rs = ps.getGeneratedKeys();
	        if (rs.next()) {
	            return rs.getInt(1); // id_pass generado
	        }
	    } catch (SQLException e) {
	        System.err.println("❌ Error al guardar clave: " + e.getMessage());
	    }
	    return -1; // error
	}
	
}
