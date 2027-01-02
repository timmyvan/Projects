
package model;

import java.time.LocalDate;

public class SaleItem {

    private int productId;
    private double salePrice;
    private int qty;

    public SaleItem(int productId, double salePrice, int qty) {
        this.productId = productId;
        this.salePrice = salePrice;
        this.qty = qty;
    }

    public int getProductId() {
        return productId;
    }

    public double getSalePrice() {
        return salePrice;
    }

    public int getQty() {
        return qty;
    }

    public double getTotalAmount() {
        return salePrice * qty;
    }

    public LocalDate getSaleDate() {
        return LocalDate.now();
    }
}
