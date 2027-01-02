import dao.*;
import dao.impl.InventoryDAOImpl;
import model.*;
import util.DBConnection;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ProductDAO productDAO = new ProductDAOImpl();
    static InventoryDAO inventoryDAO = new InventoryDAOImpl();
    static PurchaseDAO purchaseDAO = new PurchaseDAOImpl();
    static SaleDAO saleDAO = new SaleDAOImpl();

    public static void main(String[] args) {

        try {
            DBConnection.connect();

            int choice;

            do {
                System.out.println("\n===== TRANSACTION MANAGEMENT =====");
                System.out.println("1. Add Item");
                System.out.println("2. Purchase Item");
                System.out.println("3. Sell Item");
                System.out.println("4. Check Inventory");
                System.out.println("5. Exit");
                System.out.print("Choose option: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addItem();
                        break;

                    case 2:
                        purchaseItem();
                        break;

                    case 3:
                        sellItem();
                        break;

                    case 4:
                        inventoryDAO.viewInventory();
                        break;

                    case 5:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 5);

            DBConnection.con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ADD ITEM
    public static void addItem() {

        try {
            sc.nextLine();

            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Product Code: ");
            String code = sc.nextLine();

            Product product = new Product(name, code, true);

            DBConnection.con.setAutoCommit(false);

            int productId = productDAO.saveProduct(product);

            inventoryDAO.createInventory(productId);

            DBConnection.con.commit();
            DBConnection.con.setAutoCommit(true);

            System.out.println("Product Added Successfully!");

            inventoryDAO.viewInventory();

        } catch (Exception e) {

            try {
                DBConnection.con.rollback();
                DBConnection.con.setAutoCommit(true);
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }

            System.out.println("Add Item Failed: " + e.getMessage());
        }
    }

    // PURCHASE ITEM
    public static void purchaseItem() {

        try {
            System.out.print("Enter Product ID: ");
            int productId = sc.nextInt();

            System.out.print("Enter Purchase Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();

            if (price <= 0 || qty <= 0) {
                System.out.println("Price and quantity must be greater than 0!");
                return;
            }

            DBConnection.con.setAutoCommit(false);

            PurchaseItem purchase = new PurchaseItem(productId, price, qty);

            Inventory inventory = new Inventory(productId, price, 0, qty);

            purchaseDAO.savePurchaseItem(purchase);

            inventoryDAO.addStock(inventory);

            DBConnection.con.commit();
            DBConnection.con.setAutoCommit(true);

            System.out.println("Purchase Successfully!");
            System.out.println("Total Price: " + purchase.getTotalPrice());

            inventoryDAO.viewInventory();

        } catch (Exception e) {

            try {
                DBConnection.con.rollback();
                DBConnection.con.setAutoCommit(true);
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }

            System.out.println("Purchase Failed: " + e.getMessage());
        }
    }

    // SELL ITEM
    public static void sellItem() {

        try {
            System.out.print("Enter Product ID: ");
            int productId = sc.nextInt();

            System.out.print("Enter Sale Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();

            if (price <= 0 || qty <= 0) {
                System.out.println("Price and quantity must be greater than 0!");
                return;
            }

            DBConnection.con.setAutoCommit(false);

            SaleItem sale = new SaleItem(productId, price, qty);

            Inventory inventory = new Inventory(productId, 0, price, qty);

            saleDAO.saveSaleItem(sale);

            inventoryDAO.reduceStock(inventory);

            DBConnection.con.commit();
            DBConnection.con.setAutoCommit(true);

            System.out.println("Sale Successfully!");
            System.out.println("Total Amount: " + sale.getTotalAmount());

            inventoryDAO.viewInventory();

        } catch (Exception e) {

            try {
                DBConnection.con.rollback();
                DBConnection.con.setAutoCommit(true);
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }

            System.out.println("Sale Failed: " + e.getMessage());
        }
    }
}