package logica;

import java.sql.Date;

public class Usuario {
	
	int id;
	private String nombre; 
	private String paterno ;
	private String materno ;
	
	private String correo;
	private Date  fecNaci ;
	private int estatus;
	private int app ;
	private String nomApp;
	private int rol ;
	private String nomRol;
	private String clave ;

	
	
	

	
	public String getNomApp() {
		return nomApp;
	}

	public void setNomApp(String nomApp) {
		this.nomApp = nomApp;
	}

	public String getNomRol() {
		return nomRol;
	}

	public void setNomRol(String nomRol) {
		this.nomRol = nomRol;
	}





		public Usuario() {
	}
	
//	public Usuario(int id, String nombre, String paterno, String materno, String correo, Date fecNaci, int estatus, int app, int rol) {
//	    this.id = id;
//	    this.nombre = nombre;
//	    this.paterno = paterno;
//	    this.materno = materno;
//	    this.correo = correo;
//	    this.fecNaci = fecNaci;
//	    this.estatus = estatus;
//	    this.app = app;
//	    this.rol = rol;
//	}    
	
	public String getClave() {
		return clave;
	}

	public void setClave(String clave) {
		this.clave = clave;
	}
	
	public String getNombre() {
		return nombre;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getPaterno() {
		return paterno;
	}
	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}
	public String getMaterno() {
		return materno;
	}
	public void setMaterno(String materno) {
		this.materno = materno;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public Date getFecNaci() {
		return fecNaci;
	}
	public void setFecNaci(Date fecNaci) {
		this.fecNaci = fecNaci;
	}
	public int getApp() {
		return app;
	}
	public void setApp(int app) {
		this.app = app;
	}
	public int getRol() {
		return rol;
	}
	public void setRol(int rol) {
		this.rol = rol;
	}
	public int getEstatus() {
		return estatus;
	}
	public void setEstatus(int estatus) {
		this.estatus = estatus;
	}

	
	
	
	
	@Override
	public String toString() {
		return "Usuario [id=" + id + ", nombre=" + nombre + ", paterno=" + paterno + ", materno=" + materno
				+ ", correo=" + correo + ", fecNaci=" + fecNaci + ", estatus=" + estatus + ", app=" + app + ", nomApp="
				+ nomApp + ", rol=" + rol + ", nomRol=" + nomRol + ", clave=" + clave + "]";
	}
}
