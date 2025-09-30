package logica;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import java.util.Scanner;

import persistencia.ConexionMySql;
import persistencia.CifradoCesarCompleto;
//import persistencia.GestorClave;

public class CrearUsuariConClave {
	public static void crearUsuariConClave() {

		Scanner entrada = new Scanner(System.in);

		String nombre = validarSoloLetras(entrada, "🧑 Ingresa tu nombre:");
		String paterno = validarSoloLetras(entrada, "🧑 Ingresa tu apellido paterno:");
		String materno = validarSoloLetras(entrada, "🧑 Ingresa tu apellido materno:");
		String correo = ValidarCorreo.solicitarCorreoValido(entrada);
		String claveCifrada = confirmaClave(entrada);
		LocalDate fecNaci = solicitarFechaValida(entrada, 18); // 18 edad minima para el acceso
		String fechaATipoTexto = fecNaci.toString();// convertir del tipo LocalDate la fecha a string
		Period edad = calcularEdadCompleta(fecNaci);
		mostrarEdadCompleta(edad);
		int app = SeleccionarApp(entrada);
		int rol = SeleccionarRol(entrada);

	//	GestorUsuario.insertUsuarios(nombre, paterno, materno, fechaATipoTexto, correo, app, rol, claveCifrada);
	}

	public static void mostrarEdadCompleta(Period edad) {

		System.out.println("\n 🎂 Tienes " + edad.getYears() + " años, " + edad.getMonths() + " meses y "
				+ edad.getDays() + " días.\n");

	}

	public static int SeleccionarApp(Scanner entrada) {

		System.out.println(" Selecciona tu app  :  ");
		String sql = "SELECT id_app, nombre FROM Apps";

	    try (PreparedStatement stmt = ConexionMySql.getInstancia().getConnection().prepareStatement(sql);
	         ResultSet rs = stmt.executeQuery()) {

	        while (rs.next()) {
	        	System.out.println( rs.getString("id_app") + " - " + rs.getString("nombre"));
	        
	        }

	    } catch (SQLException e) {
	        System.err.println("❌ Error al obtener nombres de apps: " + e.getMessage());
	    }		int app = entrada.nextInt();
		return app;
	}

	public static int SeleccionarRol(Scanner entrada) {
		System.out.println(" Selecciona tu ROL  :  ");
		String sql = "SELECT id_rol, tipo_rol FROM Rol";

	    try (PreparedStatement stmt = ConexionMySql.getInstancia().getConnection().prepareStatement(sql);
	         ResultSet rs = stmt.executeQuery()) {

	    	while (rs.next()) {
	        	System.out.println( rs.getString("id_rol") + " - " + rs.getString("tipo_rol"));
	        }
	    } catch (SQLException e) {
	        System.err.println("❌ Error al obtener nombres del rol: " + e.getMessage());
	    }		int app = entrada.nextInt();
		return app;
	}

	public static LocalDate solicitarFechaValida(Scanner entrada, int edadMinima) {
		LocalDate fecha = null;
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		boolean valido;

		do {
			System.out.println("📅 Ingresa tu fecha de nacimiento (YYYY-MM-DD):");
			String input = entrada.next();

			try {
				fecha = LocalDate.parse(input, formato);
				Period edad = calcularEdadCompleta(fecha);
				if (edad.getYears() < edadMinima) {
					System.out.println("❌ Debes tener al menos " + edadMinima + " años. Actualmente tienes "
							+ edad.getYears() + " años, " + edad.getMonths() + " meses y " + edad.getDays() + " días.");
					valido = false;
				} else {
					valido = true;
				}

			} catch (DateTimeParseException e) {
				System.out.println("❌ Formato inválido. Usa YYYY-MM-DD y asegúrate de que sea una fecha real.");
				valido = false;
			}
		} while (!valido);

		return fecha;
	}

	public static Period calcularEdadCompleta(LocalDate fechaNacimiento) {
		// LocalDate hoy = LocalDate.now();
		return Period.between(fechaNacimiento, LocalDate.now());
	}

	public static String validarSoloLetras(Scanner entrada, String mensaje) {
		String texto;
		boolean valido;
		do {
			System.out.println(mensaje);
			texto = entrada.nextLine().trim();
			valido = texto.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$");
			if (!valido) {
				System.out.println("❌ Solo se permiten letras y espacios. Intenta de nuevo.");
			}
		} while (!valido);
		return texto;
	}

	public static String confirmaClave(Scanner entrada) {
		boolean verificar = true;
		do {
			System.out.println("🔐 Crea tu clave:");
			String claveOriginal = entrada.next();
			System.out.println("🔐 Confirma tu clave:");
			String claveConfirmar = entrada.next();

			if (claveOriginal.equals(claveConfirmar)) {
				System.out.println("🔐 LA CLAVE SE CREO  DE FORMA  CORRECTA ");
				verificar = true;
				String claveCifrada = CifradoCesarCompleto.cifrar(claveOriginal, 3);
				System.out.println(claveCifrada);
				return claveCifrada;

			} else {
				System.out.println("""
						   			\n
						   			 LA  CONTRASEÑA  NO COINCIDE
						   			INGRESALA  NUEVAMENTE
						   			\n
						""");
				verificar = false;
			}
		} while (verificar == false);

		return null;
	}
}
