package logica;

import java.sql.PreparedStatement;

import java.util.Scanner;

import persistencia.ConexionMySql;

public class EliminarUsuario {

	public static void eliminarRegistro(Scanner entrada) {
		System.out.println("""
				QUE  QUIERES ELIMINAR
				1- USUARIOS
				2- GERENTE
				 """);

		boolean elimanaRegistro = entrada.nextInt() == 1 ? eliminaUsuario(entrada) : eliminaGerente(entrada);
	}

	private static boolean eliminaGerente(Scanner entrada) {
		int idEliminar;
		boolean validar = true;
		do {

			System.out.println("Ingresa el id del gerente a eliminar: ");
			idEliminar = entrada.nextInt();

			if (idEliminar <= 0) {
				System.out.println("Id no  valido");
				validar = false;
			}
		} while (!validar);

		String obtenerIdPass = "SELECT id_pass FROM Gerente WHERE id_gerente = ?";
		String eliminarClave = "DELETE FROM clave WHERE id_pass = ?";
		String eliminarGerente = "DELETE FROM Gerente WHERE id_gerente = ?";

		try (PreparedStatement stmtObtenerPass = ConexionMySql.getInstancia().getConnection().prepareStatement(obtenerIdPass);
			 PreparedStatement stmtEliminarClave = ConexionMySql.getInstancia().getConnection().prepareStatement(eliminarClave);
			 PreparedStatement stmtEliminarGerente = ConexionMySql.getInstancia().getConnection().prepareStatement(eliminarGerente)) {
			// Obtener el id_pass del gerente
			stmtObtenerPass.setInt(1, idEliminar);
			var resultado = stmtObtenerPass.executeQuery();

			if (resultado.next()) {
				int idPass = resultado.getInt("id_pass");

				// Eliminar de la tabla clave usando id_pass
				stmtEliminarClave.setInt(1, idPass);
				stmtEliminarClave.executeUpdate();

				// Eliminar de la tabla Gerente usando id_gerente
				stmtEliminarGerente.setInt(1, idEliminar);
				int filasAfectadas = stmtEliminarGerente.executeUpdate();

				if (filasAfectadas > 0) {
					System.out.println("Gerente y clave eliminados correctamente.");
					return true;
				} else {
					System.out.println("No se encontró gerente con ese ID...");
					return false;
				}
			} else {
				System.out.println("No se encontró el id_pass para ese gerente.");
				return false;
			}

		} catch (Exception e) {
			System.out.println("Error al eliminar registros: " + e.getMessage());
		}

		return false;
	}

	private static boolean eliminaUsuario(Scanner entrada) {
		int idEliminar;
		boolean validar = true;
		do {
			System.out.println("Ingresa  el  id a eliminar  : ");
			idEliminar = entrada.nextInt();

			if (idEliminar <= 0) {
				System.out.println(" id incorrecto ");
				validar = false;
			}

		} while (!validar);

		String sqlUsuario = "DELETE FROM Usuario WHERE id_usuario = ?";
		try (PreparedStatement stmtUsuario = ConexionMySql.getInstancia().getConnection()
				.prepareStatement(sqlUsuario)) {
			stmtUsuario.setInt(1, idEliminar);
			int filaAfectada = stmtUsuario.executeUpdate();

			if (filaAfectada > 0) {

				System.out.println("Usuario Eliminado de Froma Correcta ");
				return true;
			} else {
				System.out.println("No Se Encontro Usuario Con  ese Id ...");
				return false;
			}
		} catch (Exception e) {
			System.out.println(" Error al  eliminar  registro " + e.getMessage());
		}

		return true;
	}

}
