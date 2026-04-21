package ui;

import dao.SubscriptionDAO;
import model.Subscription;

import javax.swing.*;
import java.awt.*;

public class AddSubscriptionFrame extends JFrame {

    private int userId;

    private JTextField nameField;
    private JTextField categoryField;
    private JTextField billingCycleField;
    private JTextField amountField;
    private JTextField renewalDateField;
    private JTextField statusField;
    private JButton addButton;
    private JButton backButton;

    public AddSubscriptionFrame(int userId) {
        this.userId = userId;

        setTitle("Add Subscription");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));

        panel.add(new JLabel("Subscription Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Category:"));
        categoryField = new JTextField();
        panel.add(categoryField);

        panel.add(new JLabel("Billing Cycle:"));
        billingCycleField = new JTextField();
        panel.add(billingCycleField);

        panel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        panel.add(amountField);

        panel.add(new JLabel("Next Renewal Date (YYYY-MM-DD):"));
        renewalDateField = new JTextField();
        panel.add(renewalDateField);

        panel.add(new JLabel("Status:"));
        statusField = new JTextField();
        panel.add(statusField);

        addButton = new JButton("Add");
        backButton = new JButton("Back");

        panel.add(addButton);
        panel.add(backButton);

        add(panel);

        addButton.addActionListener(e -> addSubscription());

        backButton.addActionListener(e -> {
            new DashboardFrame(userId).setVisible(true);
            dispose();
        });
    }

    private void addSubscription() {
        try {
            String subName = nameField.getText().trim();
            String category = categoryField.getText().trim();
            String billingCycle = billingCycleField.getText().trim();
            String amountText = amountField.getText().trim();
            String renewalDate = renewalDateField.getText().trim();
            String status = statusField.getText().trim();

            if (subName.isEmpty() || category.isEmpty() || billingCycle.isEmpty()
                    || amountText.isEmpty() || renewalDate.isEmpty() || status.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            double amount = Double.parseDouble(amountText);

            Subscription subscription = new Subscription(
                    userId, subName, category, billingCycle, amount, renewalDate, status
            );

            SubscriptionDAO subscriptionDAO = new SubscriptionDAO();

            if (subscriptionDAO.addSubscription(subscription)) {
                JOptionPane.showMessageDialog(this, "Subscription added successfully!");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add subscription.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Amount must be a valid number.");
        }
    }

    private void clearFields() {
        nameField.setText("");
        categoryField.setText("");
        billingCycleField.setText("");
        amountField.setText("");
        renewalDateField.setText("");
        statusField.setText("");
    }
}