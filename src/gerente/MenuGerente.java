package gerente;

public class MenuGerente {
	
	public static void menuGerente () {
		System.out.println(" DEBES DE TENER  PERMISOS  DE GERENTE  PARA PODER ACCEDER ");
		System.out.println(" INGRESA TUS  ACCESOS \n\n CORREO  :  ");
		ValidarCorreoParaAcceso.validarCorreoParaAcceder();
		System.out.println(" password  :  ");
		ValidarPassParaAccesder.validarPassParaAcceso();
	}

}
