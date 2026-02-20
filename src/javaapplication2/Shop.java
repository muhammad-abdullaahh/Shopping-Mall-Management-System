package javaapplication2;
// Shop.java
import java.util.ArrayList;
import java.util.List;

public class Shop {
    private int shopId;
    private String shopName;
    private String category;
    private List<Shop> subShops;  // Reflexive association
    
    public Shop(int shopId, String shopName, String category) {
        this.shopId = shopId;
        this.shopName = shopName;
        this.category = category;
        this.subShops = new ArrayList<>();
    }
    
    // Methods for sub-shops (reflexive association)
    public void addSubShop(Shop subShop) {
        subShops.add(subShop);
    }
    
    public void removeSubShop(int shopId) {
        subShops.removeIf(shop -> shop.getShopId() == shopId);
    }
    
    public List<Shop> getSubShops() {
        return new ArrayList<>(subShops);
    }
    
    // Getters and Setters
    public int getShopId() {
        return shopId;
    }
    
    public String getShopName() {
        return shopName;
    }
    
    public String getCategory() {
        return category;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Shop [ID: ").append(shopId)
          .append(", Name: ").append(shopName)
          .append(", Category: ").append(category);
        
        if (!subShops.isEmpty()) {
            sb.append(", Sub-shops: ").append(subShops.size());
        }
        
        sb.append("]");
        return sb.toString();
    }
    
    public void displayWithSubShops(String indent) {
        System.out.println(indent + this);
        for (Shop subShop : subShops) {
            subShop.displayWithSubShops(indent + "  ");
        }
    }
}