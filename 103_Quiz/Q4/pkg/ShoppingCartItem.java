package pkg;
import java.util.*;

public class ShoppingCartItem {
    private String itemName="nothing";
    private double itemCost=0.00;
    private int quantity=0;
    
    //1
    public ShoppingCartItem(String itemName, double itemCost, int quantity) {
        this.itemName=itemName;
        this.itemCost=itemCost;
        this.quantity=quantity;
    }
    
    //2
    public void cartToString() {
        System.out.println("You have " + quantity + " of " + itemName + " for $" + itemCost + " each.");
    }
    
    //3
    public String getItemName() {return this.itemName;}
    public int getQuantity() {return this.quantity;}
    public double getTotalCost() {return this.quantity*this.itemCost;}
    public double getTotalWithTax() {return this.getTotalCost()*1.12;}
    
    //4
    public double quantityToCostCalculator(int quantity) {return this.itemCost*quantity;}
    
    //5
    public boolean compareItemCost(ShoppingCartItem item2) {
        if(this.itemCost < item2.itemCost) return true;
        return false;
    }
    
    //6
    public ShoppingCartItem copyCart() {
        return this;
    }
}
