package ui;

import dao.SubscriptionDAO;
import model.Subscription;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewSubscriptionsFrame extends JFrame {

    private int userId;
    private JTable table;
    private DefaultTableModel model;

    public ViewSubscriptionsFrame(int userId) {
        this.userId = userId;

        setTitle("View Subscriptions");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        model = new DefaultTableModel();
        table = new JTable(model);

        model.setColumnIdentifiers(new String[]{
                "ID", "Name", "Category", "Cycle", "Amount", "Renewal Date", "Status"
        });

        loadData();

        JScrollPane scrollPane = new JScrollPane(table);

        JButton deleteButton = new JButton("Delete");
        JButton backButton = new JButton("Back");

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(deleteButton);
        bottomPanel.add(backButton);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        deleteButton.addActionListener(e -> deleteSubscription());

        backButton.addActionListener(e -> {
            new DashboardFrame(userId).setVisible(true);
            dispose();
        });
    }

    private void loadData() {
        model.setRowCount(0);

        SubscriptionDAO dao = new SubscriptionDAO();
        List<Subscription> list = dao.getSubscriptionsByUserId(userId);

        for (Subscription s : list) {
            model.addRow(new Object[]{
                    s.getSubId(),
                    s.getSubName(),
                    s.getCategory(),
                    s.getBillingCycle(),
                    s.getAmount(),
                    s.getNextRenewalDate(),
                    s.getStatus()
            });
        }
    }

    private void deleteSubscription() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a row first.");
            return;
        }

        int subId = (int) model.getValueAt(selectedRow, 0);

        SubscriptionDAO dao = new SubscriptionDAO();

        if (dao.deleteSubscription(subId)) {
            JOptionPane.showMessageDialog(this, "Deleted successfully.");
            loadData();
        } else {
            JOptionPane.showMessageDialog(this, "Delete failed.");
        }
    }
}