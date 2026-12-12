package es.studium.hotel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class ClientePersistenciaYFS
{
	private static final String URL = "jdbc:mysql://localhost:3306/hotelYFS";
	private static final String USUARIO = "hotelYFSUser";
	private static final String CLAVE_BD = "Studium2025;";

	private static final List<String> CAMPOS_LECTURA = List.of("idCliente", "nombre", "apellidos", "email", "dni", "clave");

	private static final List<String> CAMPOS_ACTUALIZABLES = List.of("nombre", "apellidos", "email", "dni", "clave");

	private static Connection getConexion() throws SQLException
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
		}
		catch (ClassNotFoundException cnf)
		{
			throw new SQLException("Driver de MySQL no encontrado. Revisa la dependencia del pom.xml", cnf);
		}
		return DriverManager.getConnection(URL, USUARIO, CLAVE_BD);
	}

	public static int crearCliente(String nombre, String apellidos, String email, String dni, String clave)
	{
		String sql = "INSERT INTO clienteYFS (nombre, apellidos, email, dni, clave) VALUES (?, ?, ?, ?, ?)";
		try (Connection con = getConexion();
				PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
		{
			pst.setString(1, nombre);
			pst.setString(2, apellidos);
			pst.setString(3, email);
			pst.setString(4, dni);
			pst.setString(5, clave);
			pst.executeUpdate();

			try (ResultSet claves = pst.getGeneratedKeys())
			{
				if (claves.next())
				{
					return claves.getInt(1);
				}
			}
		}
		catch (SQLException sqle)
		{
			System.out.println("Error de SQL al crear el cliente: " + sqle);
		}
		return -1;
	}

	public static String leerCliente(int idCliente, String campo)
	{
		if (!CAMPOS_LECTURA.contains(campo))
		{
			System.out.println("Campo no válido: " + campo);
			return null;
		}
		String sql = "SELECT " + campo + " FROM clienteYFS WHERE idCliente = ?";
		try (Connection con = getConexion(); PreparedStatement pst = con.prepareStatement(sql))
		{
			pst.setInt(1, idCliente);
			try (ResultSet rs = pst.executeQuery())
			{
				if (rs.next())
				{
					return rs.getString(1);
				}
			}
		}
		catch (SQLException sqle)
		{
			System.out.println("Error de SQL al leer el cliente: " + sqle);
		}
		return null;
	}

	public static boolean actualizarCliente(int idCliente, String campo, String nuevoValor)
	{
		if (!CAMPOS_ACTUALIZABLES.contains(campo))
		{
			System.out.println("Campo no válido o no actualizable: " + campo);
			return false;
		}
		String sql = "UPDATE clienteYFS SET " + campo + " = ? WHERE idCliente = ?";
		try (Connection con = getConexion(); PreparedStatement pst = con.prepareStatement(sql))
		{
			pst.setString(1, nuevoValor);
			pst.setInt(2, idCliente);
			return pst.executeUpdate() > 0;
		}
		catch (SQLException sqle)
		{
			System.out.println("Error de SQL al actualizar el cliente: " + sqle);
			return false;
		}
	}

	public static boolean eliminarCliente(int idCliente)
	{
		String sql = "DELETE FROM clienteYFS WHERE idCliente = ?";
		try (Connection con = getConexion(); PreparedStatement pst = con.prepareStatement(sql))
		{
			pst.setInt(1, idCliente);
			return pst.executeUpdate() > 0;
		}
		catch (SQLException sqle)
		{
			System.out.println("Error de SQL al eliminar el cliente: " + sqle);
			return false;
		}
	}
}