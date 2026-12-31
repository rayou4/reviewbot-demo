package shop;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Lecture des paniers en base. */
public final class CartRepository {

    private final Connection connection;

    /**
     * @param connection la connexion à la base
     */
    public CartRepository(Connection connection) {
        this.connection = connection;
    }

    /**
     * @param user le nom de l'utilisateur
     * @return ses articles
     * @throws SQLException si la requête échoue
     */
    public ResultSet itemsOf(String user) throws SQLException {
        Statement statement = connection.createStatement();
        return statement.executeQuery("SELECT * FROM item WHERE user = '" + user + "'");
    }
}
