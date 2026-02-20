package javaapplication2;
import java.time.LocalDate;
public abstract class UtilityBill {
    protected int billId;
    protected LocalDate dueDate;
    protected double amount;
    protected boolean paid;
    
    public UtilityBill(int billId, LocalDate dueDate) {
        this.billId = billId;
        this.dueDate = dueDate;
        this.amount = 0.0;
        this.paid = false;
    }
    
    public abstract double calculateAmount();
    
    public boolean isPaid() {
        return paid;
    }
    
    public void markAsPaid() {
        this.paid = true;
    }
    
    public int getBillId() {
        return billId;
    }
    
    public LocalDate getDueDate() {
        return dueDate;
    }
    
    public double getAmount() {
        return amount;
    }
    
    @Override
    public String toString() {
        return "Bill ID: " + billId + 
               ", Due Date: " + dueDate + 
               ", Amount: $" + String.format("%.2f", amount) + 
               ", Paid: " + (paid ? "Yes" : "No");
    }
}
