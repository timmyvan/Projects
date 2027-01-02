
package model;

public class Product {

    private int id;
    private String name;
    private String code;
    private boolean isStock;

    public Product(String name, String code, boolean isStock) {
        this.name = name;
        this.code = code;
        this.isStock = isStock;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public boolean isStock() {
        return isStock;
    }
}
