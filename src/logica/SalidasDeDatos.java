package logica;

import java.util.List;

public class SalidasDeDatos {
	
	public static void mostrarUsuarios (List<Usuario> listUser) {
	
		for (Usuario ithem : listUser) {
			
			System.out.println("ID: " + ithem.getId());
	        System.out.println("Nombre: " + ithem.getNombre());
	        System.out.println("Apellido Paterno: " + ithem.getPaterno());
	        System.out.println("Apellido Materno: " + ithem.getMaterno());
	        System.out.println("Fecha de Nacimiento: " + ithem.getFecNaci());
	        System.out.println("Correo: " + ithem.getCorreo());
	        Estatus(ithem.getEstatus());
	        App(ithem.getApp());
	        Rol(ithem.getRol());
			System.out.println("__________________________");
		}
		
	}
	
	public static void Estatus(int estatus) {
		if (estatus == 1) {
			System.out.println("Estatus: Activo");
		} else {
			System.out.println("Estatus: Inactivo");
		}
		
	}
	
	public static void App(int app) {
		switch (app) {
		case  1 ->  System.out.println("App: " + "YouTube");
		case  2 ->  System.out.println("App: " +"Prime");
		case  3 ->  System.out.println("App: " +"Disney");
		case  4 ->  System.out.println("App: " +"Netflix");
		case  5 ->  System.out.println("App: " +"Vix");
		default ->  System.out.println("App  fuera de catalogo");
		
		}
	}
	
	public static void Rol(int rol) {

		switch (rol) {
		case  1 ->  System.out.println("Rol Administrador");
		case  2 ->  System.out.println("Rol Cliente");
		case  3 ->  System.out.println("Rol Invitado");
		case  4 ->  System.out.println("Rol Metiche");
		default ->  System.out.println("Rol  fuera de catalogo");
		
		}
	}
}
