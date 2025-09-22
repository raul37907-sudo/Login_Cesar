package logica;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import persistencia.CifradoCesarCompleto;
//import persistencia.GestorClave;

public class CrearUsuariConClave {

	public static void crearUsuariConClave() {

		Scanner entrada = new Scanner(System.in);

		String nombre  = validarSoloLetras(entrada, "🧑 Ingresa tu nombre:");
		String paterno = validarSoloLetras(entrada, "🧑 Ingresa tu apellido paterno:");
		String materno = validarSoloLetras(entrada, "🧑 Ingresa tu apellido materno:");

		LocalDate fecNaci = solicitarFechaValida(entrada, 18); // 18 edad minima para el acceso
		// convertir del tipo LocalDate la fecha a string
		String fechaATipoTexto = fecNaci.toString();
		Period edad = calcularEdadCompleta(fecNaci);
		mostrarEdadCompleta(edad);

        String correo = ValidarCorreo.solicitarCorreoValido(entrada);
		String claveCifrada = validarClave(entrada);

		int app = SeleccionarApp(entrada);
		int rol = SeleccionarRol(entrada);

		// int idClave = GestorClave.insertarClaveObtenerId(claveCifrada); por que tenia
		// una tabla en especifico para la clave, l a cual ya se anexo a la tabl a
		// usuarios

		GestorUsuario.insertUsuarios(nombre, paterno, materno, fechaATipoTexto, correo, app, rol, claveCifrada);
	}
	
	
 static void mostrarEdadCompleta(Period edad) {

	System.out.println("\n 🎂 Tienes " 
				+ edad.getYears()	+ " años, " 		
				+ edad.getMonths() 	+ " meses y "    	
				+ edad.getDays()	+ " días.\n");

	}

	public static int SeleccionarApp(Scanner entrada) {

		System.out.println("""
				Selecciona tu app
				1 - YouTube
				2 - Amazon
				3 - Disney
				4 - Netflix
				5 - Vix
				""");
		int app = entrada.nextInt();
		return app;
	}

	public static int SeleccionarRol(Scanner entrada) {
		System.out.println("""
				Selecciona tu rol 
				1 - Administrador
				2 - Cliente
				3 - Invitado
				4 - Metiche
				""");
		int rol = entrada.nextInt();
		return rol;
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
		//LocalDate hoy = LocalDate.now();
		return Period.between(fechaNacimiento,  LocalDate.now());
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

	public static String validarClave(Scanner entrada) {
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
