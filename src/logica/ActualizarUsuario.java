package logica;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Scanner;

import persistencia.ConexionMySql;

//operardor terneario  
//int edad =18 ;
// String  mensajeDeEdad = edad >= 18 ? "eres mayor de edad" : "eres menor de edad";
// 
// usando  if- else 
//	 String mensajeEdad ;
// if(edad>18 ) {
//	 mensajeDeEdad = "eres mayor de edad";
//  } else {
//	  mensajeDeEdad = "eres menor de edad";
//  }

public class ActualizarUsuario {



    private final Scanner entrada = new Scanner(System.in);


    public void ejecutarActualizacion(int idUsuario, Usuario usuarioActual) {
    	
        Usuario usuarioModificado = new Usuario();

        usuarioModificado.setNombre(preguntarCampo("nombre", usuarioActual.getNombre())); 
        usuarioModificado.setPaterno(preguntarCampo("apellido paterno", usuarioActual.getPaterno()));
        usuarioModificado.setMaterno(preguntarCampo("apellido materno", usuarioActual.getMaterno()));
        usuarioModificado.setFecNaci(preguntarFecha(usuarioActual.getFecNaci()));
        usuarioModificado.setCorreo(preguntarCorreo(usuarioActual.getCorreo())); entrada.nextLine(); 
        usuarioModificado.setEstatus(preguntarEntero("estatus activo", usuarioActual.getEstatus()));
        usuarioModificado.setApp(preguntarEntero("id_app", usuarioActual.getApp()));
        usuarioModificado.setRol(preguntarEntero("id_rol", usuarioActual.getRol())); 
        usuarioModificado.setClave(usuarioActual.getClave()); // si no se modifica

        boolean actualizado = modificarRegistro(idUsuario, usuarioModificado);
        System.out.println(actualizado ? "✅ Registro actualizado correctamente." : "❌ No se pudo actualizar.");
    }

    private String preguntarCampo(String campo, String actual) {
        System.out.print("¿Modificar " + campo + " (" + actual + ")? (s/n): ");
        return entrada.nextLine().equalsIgnoreCase("s") ? pedir("Nuevo " + campo) : actual;
    }

    private Date preguntarFecha(Date actual) {
    	 System.out.print("¿Modificar fecha de nacimiento (" + actual + ")? (s/n): ");
    	    if (entrada.nextLine().equalsIgnoreCase("s")) {
    	        LocalDate fecha = CrearUsuariConClave.solicitarFechaValida(entrada, 18);
    	        return new java.sql.Date(fecha.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli());
    	    }
    	    return actual;
        }

    private String preguntarCorreo(String actual) {
        System.out.print("¿Modificar correo (" + actual + ")? (s/n): ");
        return entrada.nextLine().equalsIgnoreCase("s") ? ValidarCorreo.solicitarCorreoValido(entrada) : actual;
    }

    private int preguntarEntero(String campo, int actual) {
        System.out.print("¿Modificar " + campo + " (" + actual + ")? (s/n): ");
        return entrada.nextLine().equalsIgnoreCase("s") ? Integer.parseInt(pedir("Nuevo " + campo)) : actual;
    }

    private String pedir(String mensaje) {
        System.out.print(mensaje + ": ");
        return entrada.nextLine();
    }



	public boolean modificarRegistro(int idUsuario, Usuario usuario) {
        String sql = "UPDATE Usuario SET nombre = ?, apellido_paterno = ?, apellido_materno = ?, "
                   + "fecha_nacimiento = ?, e_mail = ?, estatus_activo = ?, id_app = ?, id_rol = ?, pass = ? WHERE id_usuario = ?";

        try (PreparedStatement stmt =ConexionMySql.getInstancia().getConnection().prepareStatement(sql)) {
            int pos = 1;
            stmt.setString(pos++, usuario.getNombre());
            stmt.setString(pos++, usuario.getPaterno());
            stmt.setString(pos++, usuario.getMaterno());
            stmt.setDate(pos++, new java.sql.Date(usuario.getFecNaci().getTime()));
            stmt.setString(pos++, usuario.getCorreo());
            stmt.setInt(pos++, usuario.getEstatus());
            stmt.setInt(pos++, usuario.getApp());
            stmt.setInt(pos++, usuario.getRol());
            stmt.setString(pos++, usuario.getClave());
            stmt.setInt(pos++, idUsuario);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error al modificar usuario: " + e.getMessage());
            return false;
        }
    }
	
	public Usuario obtenerUsuarioPorId(int idUsuario) {
	    String sql = "SELECT * FROM Usuario WHERE id_usuario = ?";
	    try (PreparedStatement stmt = ConexionMySql.getInstancia().getConnection().prepareStatement(sql)) {
	        stmt.setInt(1, idUsuario);
	        ResultSet rs = stmt.executeQuery();
	        
	        if (rs.next()) {
	            Usuario usuario = new Usuario();
	            usuario.setId     (rs.getInt("id_usuario"));
	            usuario.setNombre (rs.getString("nombre"));
	            usuario.setPaterno(rs.getString("apellido_paterno"));
	            usuario.setMaterno(rs.getString("apellido_materno"));
	            usuario.setFecNaci(rs.getDate("fecha_nacimiento"));
	            usuario.setCorreo (rs.getString("e_mail"));
	            usuario.setEstatus(rs.getInt("estatus_activo"));
	            usuario.setApp    (rs.getInt("id_app"));
	            usuario.setRol    (rs.getInt("id_rol"));
	            usuario.setClave  (rs.getString("pass"));
	            usuario.setNomApp(obtenerNombreAppPorId(rs.getInt("id_app")));
	            usuario.setNomRol(obtenerNombreRolPorId(rs.getInt("id_rol")));
	            return usuario;
	        }  else {
	            System.out.println("ℹ️ Usuario no encontrado con ID: " + idUsuario);
	        }
	        
	    } catch (SQLException e) {
	        System.err.println("❌ Error al obtener usuario: " + e.getMessage());
	    }
	    
	    return null; // si no se encuentra o hay error
	}
	
	public String obtenerNombreAppPorId(int idApp) {
	    String sql = "SELECT nombre FROM Apps WHERE id_app = ?";
	    
	    try (PreparedStatement stmt = ConexionMySql.getInstancia().getConnection().prepareStatement(sql)) {
	        stmt.setInt(1, idApp);
	        ResultSet rs = stmt.executeQuery();
	        
	        if (rs.next()) {
	            return rs.getString("nombre");
	        }
	    } catch (SQLException e) {
	        System.err.println("❌ Error al obtener nombre de app: " + e.getMessage());
	    }
	    
	    return "Desconocido";
	}
	
	
	public String obtenerNombreRolPorId(int idRol) {
	    String sql = "SELECT tipo_rol FROM Rol WHERE id_rol = ?";
	    
	    try (PreparedStatement stmt = ConexionMySql.getInstancia().getConnection().prepareStatement(sql)) {
	        stmt.setInt(1, idRol);
	        ResultSet rs = stmt.executeQuery();
	        
	        if (rs.next()) {
	            return rs.getString("tipo_rol");
	        }
	    } catch (SQLException e) {
	        System.err.println("❌ Error al obtener nombre del  rol: " + e.getMessage());
	    }
	    
	    return "Desconocido";
	}
	

}