package logica;

import java.util.Scanner;

public class ValidarCorreo {

	
	public static String solicitarCorreoValido(Scanner entrada) {
        String correo;
        do {
            System.out.println("📧 Ingresa tu correo electrónico:");
            correo = entrada.next();

            if (!esCorreoValido(correo)) {
                System.out.println("❌ Formato de correo inválido.");
            } else if (!tieneDominioPermitido(correo)) {
                System.out.println("⚠️ El dominio no está permitido. Usa un correo corporativo.");
            } else {
                return correo;
            }
        } while (true);
    }

    public static boolean esCorreoValido(String correo) {
        String regex = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$";
        return correo.matches(regex);
    }

    public static boolean tieneDominioPermitido(String correo) {
        String[] dominiosPermitidos = {"@empresa.com"
        		+ "@EMPRESA.COM", "@corporativo.mx","@CORPORATIVO.MX", "@miempresa.org","@MIEMPRESA.ORG", "@gmail.com","@GMAIL.COM","@HOTMAIL.COM","@hotmail.com" };
        for (String dominio : dominiosPermitidos) {
            if (correo.endsWith(dominio)) return true;
        }
        return false;
    }
}
