package dao;

import db.DBConnection;
import model.Subscription;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SubscriptionDAO {

    public boolean addSubscription(Subscription subscription) {
        String query = "INSERT INTO subscriptions(user_id, sub_name, category, billing_cycle, amount, next_renewal_date, status) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, subscription.getUserId());
            pst.setString(2, subscription.getSubName());
            pst.setString(3, subscription.getCategory());
            pst.setString(4, subscription.getBillingCycle());
            pst.setDouble(5, subscription.getAmount());
            pst.setString(6, subscription.getNextRenewalDate());
            pst.setString(7, subscription.getStatus());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Add Subscription Error: " + e.getMessage());
            return false;
        }
    }

    public List<Subscription> getSubscriptionsByUserId(int userId) {
        List<Subscription> list = new ArrayList<>();

        String query = "SELECT * FROM subscriptions WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, userId);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Subscription s = new Subscription();

                s.setSubId(rs.getInt("sub_id"));
                s.setUserId(rs.getInt("user_id"));
                s.setSubName(rs.getString("sub_name"));
                s.setCategory(rs.getString("category"));
                s.setBillingCycle(rs.getString("billing_cycle"));
                s.setAmount(rs.getDouble("amount"));
                s.setNextRenewalDate(rs.getString("next_renewal_date"));
                s.setStatus(rs.getString("status"));

                list.add(s);
            }

        } catch (Exception e) {
            System.out.println("Fetch Error: " + e.getMessage());
        }

        return list;
    }

    public boolean deleteSubscription(int subId) {
        String query = "DELETE FROM subscriptions WHERE sub_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, subId);
            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Delete Error: " + e.getMessage());
            return false;
        }
    }
}