
package model;

public class Inventory {

    private int productId;
    private double purchasePrice;
    private double salePrice;
    private int qty;

    public Inventory(int productId, double purchasePrice,
                     double salePrice, int qty) {
        this.productId = productId;
        this.purchasePrice = purchasePrice;
        this.salePrice = salePrice;
        this.qty = qty;
    }

    public int getProductId() {
        return productId;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public double getSalePrice() {
        return salePrice;
    }

    public int getQty() {
        return qty;
    }
}
