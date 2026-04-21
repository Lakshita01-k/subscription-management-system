package ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private int userId;

    private JButton addSubscriptionButton;
    private JButton viewSubscriptionsButton;
    private JButton logoutButton;

    public DashboardFrame(int userId) {
        this.userId = userId;

        setTitle("Dashboard");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));

        JLabel titleLabel = new JLabel("Subscription Management Dashboard", SwingConstants.CENTER);
        panel.add(titleLabel);

        addSubscriptionButton = new JButton("Add Subscription");
        viewSubscriptionsButton = new JButton("View Subscriptions");
        logoutButton = new JButton("Logout");

        panel.add(addSubscriptionButton);
        panel.add(viewSubscriptionsButton);
        panel.add(logoutButton);

        add(panel);

        addSubscriptionButton.addActionListener(e -> {
            new AddSubscriptionFrame(userId).setVisible(true);
            dispose();
        });

        viewSubscriptionsButton.addActionListener(e -> {
            new ViewSubscriptionsFrame(userId).setVisible(true);
            dispose();
        });

        logoutButton.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }
}