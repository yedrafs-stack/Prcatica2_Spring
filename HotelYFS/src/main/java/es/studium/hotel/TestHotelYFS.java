package es.studium.hotel;

public class TestHotelYFS
{
	public static void main(String[] args)
	{
		System.out.println("=== 1. CREAR clientes ===");
		int id1 = ClientePersistenciaYFS.crearCliente("Yedra", "De La Fuente Salvador", "yedra@email.com", "12345678A", "clave1");
		int id2 = ClientePersistenciaYFS.crearCliente("Laura", "Gómez Ruiz", "laura.gomez@email.com", "23456789B", "clave2");
		int id3 = ClientePersistenciaYFS.crearCliente("Carlos", "Pérez Díaz", "carlos.perez@email.com", "34567890C", "clave3");
		System.out.println("Ids generados: " + id1 + ", " + id2 + ", " + id3);

		System.out.println("\n=== 2. LEER clientes ===");
		mostrarCliente(id1);
		mostrarCliente(id2);
		mostrarCliente(id3);

		System.out.println("\n=== 3. ACTUALIZAR clientes ===");
		boolean ok1 = ClientePersistenciaYFS.actualizarCliente(id1, "email", "nuevo.email@hotel.com");
		boolean ok2 = ClientePersistenciaYFS.actualizarCliente(id2, "clave", "claveNueva2");
		System.out.println("Email del cliente " + id1 + " actualizado: " + ok1);
		System.out.println("Clave del cliente " + id2 + " actualizada: " + ok2);
		mostrarCliente(id1);
		mostrarCliente(id2);

		System.out.println("\n=== 4. ELIMINAR cliente ===");
		boolean borrado = ClientePersistenciaYFS.eliminarCliente(id3);
		System.out.println("Cliente " + id3 + " eliminado: " + borrado);
		System.out.println("Nombre del cliente " + id3 + " tras eliminarlo: " + ClientePersistenciaYFS.leerCliente(id3, "nombre"));

		System.out.println("\n=== 5. ESTADO FINAL ===");
		mostrarCliente(id1);
		mostrarCliente(id2);
		mostrarCliente(id3);
	}

	private static void mostrarCliente(int id)
	{
		String nombre = ClientePersistenciaYFS.leerCliente(id, "nombre");
		if (nombre == null)
		{
			System.out.println("El cliente " + id + " no existe");
			return;
		}
		ClienteYFS c = new ClienteYFS(id, nombre,
				ClientePersistenciaYFS.leerCliente(id, "apellidos"),
				ClientePersistenciaYFS.leerCliente(id, "email"),
				ClientePersistenciaYFS.leerCliente(id, "dni"),
				ClientePersistenciaYFS.leerCliente(id, "clave"));
		System.out.println(c);
	}
}