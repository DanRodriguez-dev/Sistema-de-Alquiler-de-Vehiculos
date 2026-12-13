package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.DotenvException;

public class Conexion {
	
	private final String URL;
	private final String USUARIO;
	private final String CONTRA;
	
	private static Conexion instancia;
	private Connection conexion;
	
	private Conexion() throws SQLException{
		try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver JDBC de SQL Server.", e);
        }
		Dotenv env;
		try {
			env = Dotenv.load();
		}catch(DotenvException e) {
			throw new SQLException("No se encontro el archivo .env");
		}
		
		URL = env.get("DB_URL");
		USUARIO = env.get("DB_USER");
		CONTRA = env.get("DB_PASSWORD");
		
		this.conexion = DriverManager.getConnection(URL, USUARIO, CONTRA);
	}
	public static synchronized Conexion getInstancia() throws SQLException {
		if(instancia == null) {
			instancia = new Conexion();
		}
		return instancia;
	}
	
	public synchronized Connection getConexion() throws SQLException{
		if(conexion == null || conexion.isClosed()) {
			conexion = DriverManager.getConnection(URL, USUARIO, CONTRA);
		}
		return conexion;
	}
	
	public synchronized void cerrarConexion() {
		try {
			if(conexion != null && !conexion.isClosed()) {
				conexion.close();
			}
		}catch(SQLException ex) {
			
		}
	}
	
}
