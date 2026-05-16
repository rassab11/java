# Shopping Cart System (Java OOP)

Console-based **Shopping Cart System** demonstrating OOP concepts:
- **Encapsulation**
- **Inheritance**
- **Polymorphism** (different product types share one `Product` base)
- **Abstraction** (`Product` is abstract)
- **File handling** (save product data)

## Features
- List products
- View product details
- Select customer
- Add items to cart
- Checkout (purchase reduces stock)
- Add new products
- Search products
- Save data to `products.txt`

## How to Run
1. Compile:
```bash
javac *.java
```
2. Run:
```bash
java ShoppingMain
```

## Files
- `ShoppingMain.java` — menu + entry point
- Product models: `Product` (abstract), `Electronics`, `Clothing`, `Grocery`
- Cart & customer models: `CartItem`, `Customer`
