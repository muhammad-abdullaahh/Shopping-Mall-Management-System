package javaapplication2;
// ShoppingMall.java
import java.util.ArrayList;
import java.util.List;

public class ShoppingMall {
    private String mallName;
    private String address;
    private List<Shop> shops;
    private FoodCourt foodCourt;
    
    public ShoppingMall(String mallName, String address, FoodCourt foodCourt) {
        this.mallName = mallName;
        this.address = address;
        this.foodCourt = foodCourt;
        this.shops = new ArrayList<>();
    }
    
    public void addShops(int shopId, String shopName, String category) {
        Shop shop = new Shop(shopId, shopName, category);
        shops.add(shop);
        System.out.println("Added shop: " + shop);
    }
    
    public void addShop(Shop shop) {
        shops.add(shop);
        System.out.println("Added shop: " + shop);
    }
    
    public void removeShop(int shopId) {
        boolean removed = shops.removeIf(shop -> shop.getShopId() == shopId);
        if (removed) {
            System.out.println("Removed shop with ID: " + shopId);
        } else {
            System.out.println("Shop with ID " + shopId + " not found");
        }
    }
    
    public List<Shop> listShops() {
        return new ArrayList<>(shops);
    }
    
    public void payAllBills() {
        System.out.println("\n--- Paying All Bills for " + mallName + " ---");
        foodCourt.payAllBills();
    }
    
    public void addBillToFoodCourt(UtilityBill bill) {
        foodCourt.addBill(bill);
    }
    
    public void displayMallInfo() {
        System.out.println("\n=== " + mallName + " ===");
        System.out.println("Address: " + address);
        System.out.println("Food Court: " + foodCourt);
        System.out.println("\nShops (" + shops.size() + " total):");
        for (Shop shop : shops) {
            shop.displayWithSubShops("  ");
        }
        System.out.println("\nBills in Food Court:");
        for (UtilityBill bill : foodCourt.getBills()) {
            System.out.println("  " + bill);
        }
    }
    
    public String getMallName() {
        return mallName;
    }
    
    public String getAddress() {
        return address;
    }
    
    public FoodCourt getFoodCourt() {
        return foodCourt;
    }
}
