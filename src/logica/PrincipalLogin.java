package logica;

import java.sql.Connection;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import persistencia.ConexionMySql;

public class PrincipalLogin {

	public static void main(String[] args) {

		fecha();
		validarConexion();
		//CrearUsuariConClave.crearUsuariConClave();
		VerDatos.verDatosGenerales();
		Busqueda.busquedaInteligente();

	}

	public static void fecha() {

		LocalDateTime fechaHora = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"); // Formato personalizado
		String fechaFormateada = fechaHora.format(formatter);
		System.out.println("Fecha  y  hora " + fechaFormateada);
	}

	public static void validarConexion() {

		Connection conn = ConexionMySql.getInstancia().getConnection();

		if (conn != null) {
			System.out.println(" 🎉 Puedes usar la conexión a MySql:::");
		} else {
			System.out.println("⚠️ No se pudo establecer la conexión");
		}

	}



}
