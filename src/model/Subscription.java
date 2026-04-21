package model;

public class Subscription {
    private int subId;
    private int userId;
    private String subName;
    private String category;
    private String billingCycle;
    private double amount;
    private String nextRenewalDate;
    private String status;

    public Subscription() {
    }

    public Subscription(int userId, String subName, String category, String billingCycle,
                        double amount, String nextRenewalDate, String status) {
        this.userId = userId;
        this.subName = subName;
        this.category = category;
        this.billingCycle = billingCycle;
        this.amount = amount;
        this.nextRenewalDate = nextRenewalDate;
        this.status = status;
    }

    public int getSubId() {
        return subId;
    }

    public void setSubId(int subId) {
        this.subId = subId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getSubName() {
        return subName;
    }

    public void setSubName(String subName) {
        this.subName = subName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getBillingCycle() {
        return billingCycle;
    }

    public void setBillingCycle(String billingCycle) {
        this.billingCycle = billingCycle;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getNextRenewalDate() {
        return nextRenewalDate;
    }

    public void setNextRenewalDate(String nextRenewalDate) {
        this.nextRenewalDate = nextRenewalDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}