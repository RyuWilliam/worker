package co.edu.uptc.ariworker.messaging;

public class PurchaseResultEvent {
    private String userEmail;
    private String userName;
    private String paymentStatus;
    private String paymentReason;
    private Integer purchaseId;
    private String eventName;
    private Double totalAmount;

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public String getPaymentReason() { return paymentReason; }
    public void setPaymentReason(String paymentReason) { this.paymentReason = paymentReason; }

    public Integer getPurchaseId() { return purchaseId; }
    public void setPurchaseId(Integer purchaseId) { this.purchaseId = purchaseId; }

    public String getEventName() { return eventName; }
    public void setEventName(String eventName) { this.eventName = eventName; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }
}