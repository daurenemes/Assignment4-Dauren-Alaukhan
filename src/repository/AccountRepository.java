package repository;

import database.DatabaseConnection;
import java.sql.*;

public class AccountRepository {

    public ResultSet findById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps =
                conn.prepareStatement("SELECT * FROM accounts WHERE account_id=?");
        ps.setInt(1, id);
        return ps.executeQuery();
    }

    public void updateBalance(int id, int amount, boolean add) throws SQLException {
        String sql = add
                ? "UPDATE accounts SET balance = balance + ? WHERE account_id=?"
                : "UPDATE accounts SET balance = balance - ? WHERE account_id=?";

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, amount);
        ps.setInt(2, id);
        ps.executeUpdate();
    }

    public void insert(int id, String fn, String ln, String pass) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps =
                conn.prepareStatement(
                        "INSERT INTO accounts(account_id,first_name,last_name,pass) VALUES(?,?,?,?)");
        ps.setInt(1, id);
        ps.setString(2, fn);
        ps.setString(3, ln);
        ps.setString(4, pass);
        ps.executeUpdate();
    }
}
