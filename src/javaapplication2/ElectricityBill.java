package javaapplication2;
import java.time.LocalDate;

public class ElectricityBill extends UtilityBill {
    private double unitsConsumed;
    private double ratePerUnit;
    
    public ElectricityBill(int billId, LocalDate dueDate, double unitsConsumed, double ratePerUnit) {
        super(billId, dueDate);
        this.unitsConsumed = unitsConsumed;
        this.ratePerUnit = ratePerUnit;
        this.amount = calculateAmount();
    }
    
    @Override
    public double calculateAmount() {
        return unitsConsumed * ratePerUnit;
    }
    
    public double getUnitsConsumed() {
        return unitsConsumed;
    }
    
    public double getRatePerUnit() {
        return ratePerUnit;
    }
    
    @Override
    public String toString() {
        return "Electricity " + super.toString() + 
               ", Units: " + unitsConsumed + 
               ", Rate: $" + ratePerUnit + "/unit";
    }
}