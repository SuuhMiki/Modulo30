/**
 * 
 */
package dao.generic.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

	private static Connection connection;

	private ConnectionFactory(Connection connection) {

	}

	public static Connection getConnection() throws SQLException {
		if (connection == null) {
			connection = initConnection();
			return connection;
		} else if (connection.isClosed()) {
			connection = initConnection();
			return connection;
		} else {
			return connection;
		}
	}

	private static Connection initConnection() {
		try {
			// H2 Database - banco em memória para desenvolvimento e testes
			// Para usar PostgreSQL, descomente a linha abaixo e comente a linha do H2
			// return DriverManager.getConnection("jdbc:postgresql://localhost:5432/vendas_online", "postgres", "123456");
			return DriverManager.getConnection("jdbc:h2:mem:vendas_online;DB_CLOSE_DELAY=-1;INIT=RUNSCRIPT FROM 'classpath:setup-database-h2.sql'", "sa", "");
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

}
