package javaapplication2;
import java.time.LocalDate;
public class JavaApplication2 {

       public static void main(String[] args) {
        System.out.println("=== SHOPPING MALL MANAGEMENT SYSTEM ===\n");
        
        // Create a FoodCourt
        FoodCourt foodCourt = new FoodCourt(15, 200);
        
        // Create a Shopping Mall
        ShoppingMall mall = new ShoppingMall(
            "Grand City Mall", 
            "123 Main Street, Downtown",
            foodCourt
        );
        
        // Add shops to the mall
        System.out.println("--- Adding Shops ---");
        mall.addShops(101, "Apple Store", "Electronics");
        mall.addShops(102, "Nike", "Sportswear");
        mall.addShops(103, "Starbucks", "Coffee Shop");
        
        // Create shops with sub-shops (reflexive association)
        System.out.println("\n--- Creating Shop with Sub-shops ---");
        
        // Main department store
        Shop departmentStore = new Shop(201, "Mega Department Store", "Department Store");
        
        // Add sub-shops to the department store
        Shop electronicsSection = new Shop(2011, "Electronics Section", "Electronics");
        Shop clothingSection = new Shop(2012, "Clothing Section", "Fashion");
        Shop homeSection = new Shop(2013, "Home Goods Section", "Home & Living");
        
        departmentStore.addSubShop(electronicsSection);
        departmentStore.addSubShop(clothingSection);
        departmentStore.addSubShop(homeSection);
        
        // Add a sub-shop to electronics section (nested reflexive)
        Shop phoneAccessories = new Shop(20111, "Phone Accessories", "Electronics");
        electronicsSection.addSubShop(phoneAccessories);
        
        // Add the department store to the mall
        mall.addShop(departmentStore);
        
        // Create and add utility bills
        System.out.println("\n--- Creating Utility Bills ---");
        
        // Electricity bills
        LocalDate dueDate1 = LocalDate.now().plusDays(15);
        LocalDate dueDate2 = LocalDate.now().plusDays(20);
        LocalDate dueDate3 = LocalDate.now().plusDays(25);
        
        ElectricityBill elecBill1 = new ElectricityBill(1001, dueDate1, 2500.5, 0.15);
        ElectricityBill elecBill2 = new ElectricityBill(1002, dueDate2, 1800.75, 0.15);
        
        // Water bills
        WaterBill waterBill1 = new WaterBill(2001, dueDate1, 50000.0, 0.002);
        WaterBill waterBill2 = new WaterBill(2002, dueDate3, 35000.0, 0.002);
        
        // Add bills to food court
        mall.addBillToFoodCourt(elecBill1);
        mall.addBillToFoodCourt(elecBill2);
        mall.addBillToFoodCourt(waterBill1);
        mall.addBillToFoodCourt(waterBill2);
        
        // Display mall information
        mall.displayMallInfo();
        
        // List all shops
        System.out.println("\n--- Listing All Shops ---");
        for (Shop shop : mall.listShops()) {
            System.out.println("  " + shop);
        }
        
        // Pay all bills
        mall.payAllBills();
        
        // Remove a shop
        System.out.println("\n--- Removing a Shop ---");
        mall.removeShop(102);
        
        // Verify shop was removed
        System.out.println("\n--- Shops after removal ---");
        for (Shop shop : mall.listShops()) {
            System.out.println("  " + shop);
        }
        
        // Try to remove a non-existent shop
        System.out.println("\n--- Attempting to remove non-existent shop ---");
        mall.removeShop(999);
        
        System.out.println("\n=== SYSTEM DEMONSTRATION COMPLETE ===");
    }
    
}
