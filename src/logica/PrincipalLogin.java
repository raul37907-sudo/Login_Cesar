package logica;

import java.sql.Connection;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
//import java.util.Scanner;

//import persistencia.CifradoCesarCompleto;
import persistencia.ConexionMySql;

public class PrincipalLogin {

	public static void main(String[] args) {

		fecha();
		validarConexion();
		CrearUsuariConClave.crearUsuariConClave();

	}

	public static void fecha() {

		LocalDateTime fechaHora = LocalDateTime.now();

		// Formato personalizado
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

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

//	@SuppressWarnings("resource")
//	public static void Cifrado() {
//
//		System.out.println("\n \n CREA  TU  CLAVE \n");
//		Scanner entrada = new Scanner(System.in);
//		String text = entrada.next();
//		System.out.println(CifradoCesarCompleto.cifrar(text, 3));
//
//	}

}
