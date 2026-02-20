package javaapplication2;

// FoodCourt.java
import java.util.ArrayList;
import java.util.List;

public class FoodCourt {
    private int noOfStalls;
    private int seatingCapacity;
    private List<UtilityBill> bills;
    
    public FoodCourt(int noOfStalls, int seatingCapacity) {
        this.noOfStalls = noOfStalls;
        this.seatingCapacity = seatingCapacity;
        this.bills = new ArrayList<>();
    }
    
    public void addBill(UtilityBill bill) {
        bills.add(bill);
    }
    
    public List<UtilityBill> getBills() {
        return new ArrayList<>(bills);
    }
    
    public void payAllBills() {
        for (UtilityBill bill : bills) {
            if (!bill.isPaid()) {
                bill.markAsPaid();
                System.out.println("Paid: " + bill);
            }
        }
    }
    
    public int getNoOfStalls() {
        return noOfStalls;
    }
    
    public int getSeatingCapacity() {
        return seatingCapacity;
    }
    
    @Override
    public String toString() {
        return "FoodCourt [Stalls: " + noOfStalls + 
               ", Seating: " + seatingCapacity + 
               ", Bills: " + bills.size() + "]";
    }
}
