package javaapplication2;

import java.time.LocalDate;

public class WaterBill extends UtilityBill {
    private double litersConsumed;
    private double ratePerLiter;
    
    public WaterBill(int billId, LocalDate dueDate, double litersConsumed, double ratePerLiter) {
        super(billId, dueDate);
        this.litersConsumed = litersConsumed;
        this.ratePerLiter = ratePerLiter;
        this.amount = calculateAmount();
    }
    
    @Override
    public double calculateAmount() {
        return litersConsumed * ratePerLiter;
    }
    
    public double getLitersConsumed() {
        return litersConsumed;
    }
    
    public double getRatePerLiter() {
        return ratePerLiter;
    }
    
    @Override
    public String toString() {
        return "Water " + super.toString() + 
               ", Liters: " + litersConsumed + 
               ", Rate: $" + ratePerLiter + "/liter";
    }
}