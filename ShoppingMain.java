import java.util.*;
import java.io.*;

// ================================================
//  ABSTRACTION — Abstract Product
// ================================================
abstract class Product {
    private String  productId;      // ENCAPSULATION
    private String  name;
    private double  price;
    private int     stock;
    private String  brand;

    public Product(String id, String name, double price, int stock, String brand) {
        this.productId = id; this.name = name;
        this.price = price;  this.stock = stock; this.brand = brand;
    }

    public abstract String getCategory();       // ABSTRACTION
    public abstract double getDiscount();
    public abstract String getSpecs();

    public double getFinalPrice() { return price - (price * getDiscount() / 100); }

    public boolean purchase(int qty) {
        if (qty > stock) { System.out.println("[!] Only " + stock + " in stock."); return false; }
        stock -= qty;
        return true;
    }

    public void displayProduct() {
        System.out.println("  ------------------------------------------");
        System.out.printf ("  [%s] %s | Brand: %s%n", getCategory(), name, brand);
        System.out.printf ("  Price: Rs. %.0f  Discount: %.0f%%  Final: Rs. %.0f%n",
                price, getDiscount(), getFinalPrice());
        System.out.println("  Stock : " + stock);
        System.out.println(getSpecs());
    }

    // Getters & Setters (ENCAPSULATION)
    public String getProductId() { return productId; }
    public String getName()      { return name; }
    public double getPrice()     { return price; }
    public int    getStock()     { return stock; }
    public String getBrand()     { return brand; }
    public void   setPrice(double p) { this.price = p; }
    public void   setStock(int s)    { this.stock = s; }

    @Override public String toString() {
        return String.format("%-8s | %-25s | %-12s | Rs. %-8.0f | Stock: %d",
                productId, name, getCategory(), getFinalPrice(), stock);
    }
}

// ================================================
//  INHERITANCE — Electronics extends Product
// ================================================
class Electronics extends Product {

    private String  warranty;       // ENCAPSULATION
    private boolean hasFreeDelivery;

    public Electronics(String id, String name, double price, int stock,
                       String brand, String warranty, boolean freeDelivery) {
        super(id, name, price, stock, brand);
        this.warranty        = warranty;
        this.hasFreeDelivery = freeDelivery;
    }

    @Override public String getCategory() { return "Electronics"; }
    @Override public double getDiscount() { return 5.0; }   // 5% on electronics
    @Override public String getSpecs() {
        return String.format("  Warranty: %s  Free Delivery: %s",
                warranty, hasFreeDelivery ? "Yes" : "No");
    }
}

// ================================================
//  INHERITANCE — Clothing extends Product
// ================================================
class Clothing extends Product {

    private String size;
    private String color;
    private String material;

    public Clothing(String id, String name, double price, int stock,
                    String brand, String size, String color, String material) {
        super(id, name, price, stock, brand);
        this.size = size; this.color = color; this.material = material;
    }

    @Override public String getCategory() { return "Clothing"; }
    @Override public double getDiscount() { return 15.0; }  // 15% on clothing
    @Override public String getSpecs() {
        return String.format("  Size: %s  Color: %s  Material: %s", size, color, material);
    }

    public String getSize()     { return size; }
    public String getColor()    { return color; }
}

// ================================================
//  INHERITANCE — Grocery extends Product
// ================================================
class Grocery extends Product {

    private String expiryDate;
    private boolean isOrganic;
    private String unit;    // kg / litre / piece

    public Grocery(String id, String name, double price, int stock,
                   String brand, String expiryDate, boolean isOrganic, String unit) {
        super(id, name, price, stock, brand);
        this.expiryDate = expiryDate;
        this.isOrganic  = isOrganic;
        this.unit       = unit;
    }

    @Override public String getCategory() { return "Grocery"; }
    @Override public double getDiscount() { return isOrganic ? 0 : 10.0; } // 10% non-organic
    @Override public String getSpecs() {
        return String.format("  Expiry: %s  Organic: %s  Unit: %s",
                expiryDate, isOrganic ? "Yes" : "No", unit);
    }
}

// ================================================
//  ENCAPSULATION — CartItem
// ================================================
class CartItem {
    private Product product;  // ENCAPSULATION
    private int     quantity;

    public CartItem(Product product, int quantity) {
        this.product = product; this.quantity = quantity;
    }

    public double getSubtotal()     { return product.getFinalPrice() * quantity; }
    public Product getProduct()     { return product; }
    public int     getQuantity()    { return quantity; }
    public void    setQuantity(int q){ this.quantity = q; }

    @Override public String toString() {
        return String.format("  %-25s x%-3d  Rs. %.0f each  =  Rs. %.0f",
                product.getName(), quantity, product.getFinalPrice(), getSubtotal());
    }
}

// ================================================
//  ENCAPSULATION — Customer class
// ================================================
class Customer {
    private String  customerId;
    private String  name;
    private String  phone;
    private String  address;
    private List<CartItem> cart    = new ArrayList<>();
    private List<String>   orders  = new ArrayList<>();

    public Customer(String id, String name, String phone, String address) {
        this.customerId = id; this.name = name;
        this.phone = phone;   this.address = address;
    }

    public void addToCart(Product p, int qty) {
        // Check if already in cart — update quantity
        for (CartItem item : cart)
            if (item.getProduct().getProductId().equals(p.getProductId())) {
                item.setQuantity(item.getQuantity() + qty);
                System.out.println("[CART] Updated quantity for: " + p.getName());
                return;
            }
        cart.add(new CartItem(p, qty));
        System.out.println("[CART] Added: " + p.getName() + " x" + qty);
    }

    public double checkout() {
        if (cart.isEmpty()) { System.out.println("[!] Cart is empty."); return 0; }
        double total = 0;
        System.out.println("\n===== ORDER RECEIPT =====");
        System.out.println("Customer : " + name);
        System.out.println("Address  : " + address);
        System.out.println("-".repeat(55));
        for (CartItem item : cart) {
            if (!item.getProduct().purchase(item.getQuantity())) return 0;
            System.out.println(item);
            total += item.getSubtotal();
        }
        System.out.println("-".repeat(55));
        System.out.printf("  TOTAL: Rs. %.0f%n", total);
        orders.add("Order of Rs. " + (int)total + " — " + cart.size() + " items");
        cart.clear();
        System.out.println("[ORDER PLACED] Thank you, " + name + "!");
        return total;
    }

    public void viewCart() {
        System.out.println("\n===== CART: " + name + " =====");
        if (cart.isEmpty()) { System.out.println("  Cart is empty."); return; }
        double total = 0;
        for (CartItem i : cart) { System.out.println(i); total += i.getSubtotal(); }
        System.out.printf("  Total: Rs. %.0f%n", total);
    }

    // Getters
    public String getCustomerId() { return customerId; }
    public String getName()       { return name; }
    public List<CartItem> getCart(){ return cart; }
    public List<String> getOrders(){ return orders; }

    @Override public String toString() {
        return String.format("%-8s | %-20s | %s", customerId, name, phone);
    }
}

// ================================================
//  MAIN
// ================================================
public class ShoppingMain {

    static Scanner sc        = new Scanner(System.in);
    static List<Product>  products  = new ArrayList<>();
    static List<Customer> customers = new ArrayList<>();
    static Customer currentCustomer = null;
    static int counter = 100;

    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("   SHOPPING CART SYSTEM (Java OOP)         ");
        System.out.println("============================================");
        loadSampleData();

        boolean run = true;
        while (run) {
            printMenu();
            int c = readInt("Choice: ");
            switch (c) {
                case 1:  listProducts();         break;
                case 2:  viewProductDetails();   break;
                case 3:  loginCustomer();        break;
                case 4:  addToCart();            break;
                case 5:  viewCart();             break;
                case 6:  checkout();             break;
                case 7:  addProduct();           break;
                case 8:  searchProduct();        break;
                case 9:  saveData();             break;
                case 0:  saveData(); System.out.println("Goodbye!"); run = false; break;
                default: System.out.println("[!] Invalid.");
            }
        }
        sc.close();
    }

    static void printMenu() {
        String cust = currentCustomer == null ? "Not logged in" : currentCustomer.getName();
        System.out.println("\n====== SHOP MENU  [" + cust + "] ======");
        System.out.println(" 1. List All Products  [POLYMORPHISM]");
        System.out.println(" 2. View Product Details");
        System.out.println(" 3. Select Customer");
        System.out.println(" 4. Add to Cart");
        System.out.println(" 5. View My Cart");
        System.out.println(" 6. Checkout");
        System.out.println(" 7. Add New Product");
        System.out.println(" 8. Search Product");
        System.out.println(" 9. Save Data [FILE HANDLING]");
        System.out.println(" 0. Exit");
        System.out.println("=====================================");
    }

    static void listProducts() {
        System.out.println("\n===== PRODUCTS =====");
        // POLYMORPHISM — toString() and getCategory() differ per subclass
        for (Product p : products) System.out.println(p);
    }

    static void viewProductDetails() {
        String id = readStr("Product ID: ");
        for (Product p : products)
            if (p.getProductId().equalsIgnoreCase(id)) { p.displayProduct(); return; }
        System.out.println("[!] Not found.");
    }

    static void loginCustomer() {
        System.out.println("Customers:");
        for (Customer c : customers) System.out.println("  " + c);
        String id = readStr("Enter Customer ID: ");
        for (Customer c : customers)
            if (c.getCustomerId().equalsIgnoreCase(id)) { currentCustomer = c;
                System.out.println("Welcome, " + c.getName() + "!"); return; }
        System.out.println("[!] Not found.");
    }

    static void addToCart() {
        if (currentCustomer == null) { System.out.println("[!] Please select a customer first."); return; }
        String pid = readStr("Product ID: ");
        int    qty = readInt("Quantity: ");
        for (Product p : products)
            if (p.getProductId().equalsIgnoreCase(pid)) { currentCustomer.addToCart(p, qty); return; }
        System.out.println("[!] Product not found.");
    }

    static void viewCart() {
        if (currentCustomer == null) { System.out.println("[!] Please select a customer first."); return; }
        currentCustomer.viewCart();
    }

    static void checkout() {
        if (currentCustomer == null) { System.out.println("[!] Please select a customer first."); return; }
        currentCustomer.checkout();
        saveData();
    }

    static void addProduct() {
        System.out.println("Category: 1=Electronics  2=Clothing  3=Grocery");
        int cat = readInt("Choose: ");
        String id    = "P" + (++counter);
        String name  = readStr("Product Name: ");
        double price = readDouble("Price (Rs): ");
        int    stock = readInt("Stock: ");
        String brand = readStr("Brand: ");

        if (cat == 1) {
            String warranty = readStr("Warranty: ");
            products.add(new Electronics(id, name, price, stock, brand, warranty, true));
        } else if (cat == 2) {
            String size  = readStr("Size: ");
            String color = readStr("Color: ");
            products.add(new Clothing(id, name, price, stock, brand, size, color, "Cotton"));
        } else {
            String expiry = readStr("Expiry Date: ");
            products.add(new Grocery(id, name, price, stock, brand, expiry, false, "kg"));
        }
        System.out.println("[+] Product added: " + id);
    }

    static void searchProduct() {
        String kw = readStr("Search keyword: ").toLowerCase();
        System.out.println("\n===== SEARCH RESULTS =====");
        boolean found = false;
        for (Product p : products)
            if (p.getName().toLowerCase().contains(kw) ||
                p.getCategory().toLowerCase().contains(kw)) { System.out.println(p); found = true; }
        if (!found) System.out.println("  No results.");
    }

    // FILE HANDLING
    static void saveData() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("products.txt"))) {
            for (Product p : products) pw.println(p.toString());
            System.out.println("[FILE] Products saved.");
        } catch (IOException e) { System.out.println("[FILE ERROR] " + e.getMessage()); }
    }

    static void loadSampleData() {
        // POLYMORPHISM — different subclasses stored in same List<Product>
        products.add(new Electronics("P001","Samsung Galaxy S23",  150000, 10, "Samsung",  "1 Year",true));
        products.add(new Electronics("P002","HP Laptop 15",         95000, 5,  "HP",       "2 Years",true));
        products.add(new Clothing   ("P003","Polo Shirt",             3500, 50, "Bonanza",  "M","Blue","Cotton"));
        products.add(new Clothing   ("P004","Jeans",                  4500, 30, "Levis",    "32","Black","Denim"));
        products.add(new Grocery    ("P005","Basmati Rice 5kg",       1200, 100,"Falak",   "2026-01-01",false,"kg"));
        products.add(new Grocery    ("P006","Olive Oil (Organic)",    2500,  20,"Al-Bayt", "2025-06-01",true,"litre"));

        customers.add(new Customer("C001","Ali Hassan",  "0300-1234567","Lahore, Pakistan"));
        customers.add(new Customer("C002","Sara Malik",  "0301-9876543","Karachi, Pakistan"));
        System.out.println("[SYSTEM] Shop data loaded.\n");
    }

    static String readStr(String p)    { System.out.print(p); return sc.nextLine().trim(); }
    static int readInt(String p) {
        while(true) { try { System.out.print(p); return Integer.parseInt(sc.nextLine().trim()); }
                      catch(Exception e) { System.out.println("[!] Enter a number."); } }
    }
    static double readDouble(String p) {
        while(true) { try { System.out.print(p); return Double.parseDouble(sc.nextLine().trim()); }
                      catch(Exception e) { System.out.println("[!] Enter a number."); } }
    }
}
