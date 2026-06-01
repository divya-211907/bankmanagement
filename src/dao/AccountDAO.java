package dao;

import model.Account;
import java.sql.*;
import java.util.*;

public class AccountDAO {

    Connection con = DBConnection.getConnection();

    public void addAccount(Account a) {
        try {
            String sql = "INSERT INTO account(name,balance) VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, a.getName());
            ps.setDouble(2, a.getBalance());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public List<Account> getAllAccounts() {
        List<Account> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM account";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Account a = new Account();
                a.setId(rs.getInt("id"));
                a.setName(rs.getString("name"));
                a.setBalance(rs.getDouble("balance"));
                list.add(a);
            }

        } catch (Exception e) {
            System.out.println(e);
        }

        return list;
    }

    public void deposit(int id, double amt) {
        try {
            String sql = "UPDATE account SET balance = balance + ? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amt);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void withdraw(int id, double amt) {
        try {
            String sql = "UPDATE account SET balance = balance - ? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amt);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void delete(int id) {
        try {
            String sql = "DELETE FROM account WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}