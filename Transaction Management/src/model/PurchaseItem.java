
package model;

public class PurchaseItem {

    private int productId;
    private double purchasePrice;
    private int qty;

    public PurchaseItem(int productId, double purchasePrice, int qty) {
        this.productId = productId;
        this.purchasePrice = purchasePrice;
        this.qty = qty;
    }

    public int getProductId() {
        return productId;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public int getQty() {
        return qty;
    }

    public double getTotalPrice() {
        return purchasePrice * qty;
    }
}
