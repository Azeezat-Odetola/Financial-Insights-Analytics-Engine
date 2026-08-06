import java.util.Date;

public class FinancialTransaction {
   private String transactionId;
    private String title;
    private String description;
    private double amount;
    private String category;
    private String paymentMethod;
    private Date date;

    public FinancialTransaction(String transactionId, String title, String description, double amount, String category, String paymentMethod, Date date) {
        this.transactionId = transactionId;
        this.title = title;
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.paymentMethod = paymentMethod;
        this.date = date;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId='" + transactionId + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", amount=" + amount +
                ", category='" + category + '\'' +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", date=" + date +
                '}';
    }


    public String toStringInCSVFormat() {
        return transactionId + ',' +
                 title + ',' + description + ',' +
                 amount + ',' +
                category + ',' +
                paymentMethod + ',' +
                date;
    }
}
