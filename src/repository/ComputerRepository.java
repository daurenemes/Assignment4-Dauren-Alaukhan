package repository;

import database.DatabaseConnection;
import java.sql.*;

public class ComputerRepository {

    public ResultSet getFree() throws SQLException {
        return DatabaseConnection.getConnection()
                .prepareStatement("SELECT computer_id FROM computers WHERE status='F'")
                .executeQuery();
    }

    public ResultSet getTaken() throws SQLException {
        return DatabaseConnection.getConnection()
                .prepareStatement("SELECT computer_id, account_id FROM computers WHERE status='T'")
                .executeQuery();
    }

    public void take(int computerId, int accountId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        conn.setAutoCommit(false);

        PreparedStatement ps1 =
                conn.prepareStatement("UPDATE accounts SET balance = balance - 2500 WHERE account_id=?");
        ps1.setInt(1, accountId);
        ps1.executeUpdate();

        PreparedStatement ps2 =
                conn.prepareStatement("UPDATE computers SET status='T', account_id=? WHERE computer_id=?");
        ps2.setInt(1, accountId);
        ps2.setInt(2, computerId);
        ps2.executeUpdate();

        conn.commit();
    }

    public void free(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps =
                conn.prepareStatement("UPDATE computers SET status='F', account_id=NULL WHERE computer_id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}
