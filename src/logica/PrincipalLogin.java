package logica;

import java.sql.Connection;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import persistencia.ConexionMySql;
import gerente.CrearGerente;
import gerente.MenuGerente;

public class PrincipalLogin {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);
		fecha();
		validarConexion();
		//menu(entrada);
//		CrearGerente.newGerente();
//		EliminarUsuario.eliminarRegistro(entrada);
		gerente.buscaGerente.busquedaInteligenteGerente();		
		// CrearUsuariConClave.crearUsuariConClave();
//		
		//
//		ActualizarUsuario actualizador = new ActualizarUsuario();
//		actualizador.obtenerUsuarioPorId(1);
		// actualizarBase (entrada);

	}

	public static void menu(Scanner entrada) {
		System.out.println("""
				\n QUE QUIERES HACER :
				1- VER DATOS  GENERALES
				2- RALIZAR  BUSQUEDA
				3- MODIFICAR  BASE DE DATOS
				""");
		int opcion = entrada.nextInt();
		switch (opcion) {
		case 1 -> VerDatos.verDatosGenerales();
		case 2 -> Busqueda.busquedaInteligente();
		case 3 -> gerente.MenuGerente.menuGerente();
		default -> System.out.println("OPCION INCORRECTA");
		}

	}

	public static void actualizarBase(Scanner entrada) {
		ActualizarUsuario actualizador = new ActualizarUsuario();

		System.out.println("Ingresa el  Id a modificar");
		int id_usuario = entrada.nextInt();

		Usuario usuarioActual = actualizador.obtenerUsuarioPorId(id_usuario);

		if (usuarioActual != null) {
			actualizador.ejecutarActualizacion(id_usuario, usuarioActual);
		} else {
			System.out.println("❌ Usuario no encontrado.");
		}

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

	public static Connection usoConexion() {
		Connection conectar = ConexionMySql.getInstancia().getConnection();
		return conectar;
	}

}
