# MiniStore Android App

MiniStore is a lightweight, modern Android Point-of-Sale (POS) and inventory management mobile application built for small retail stores, minimarkets, and convenience shops. It provides an intuitive interface for managing products, cart checkout, payment processing, and transaction history tracking.

---

## Features

- **User Authentication & Authorization**: Secure user registration and login system with credentials stored locally in an SQLite database.
- **Product Catalog & Inventory Management**: Displays available store products with real-time stock quantities and prices. Stock levels automatically update upon checkout.
- **Shopping Cart & Checkout**: Allows users to select product quantities, calculate subtotals and grand totals in Indonesian Rupiah (IDR), and choose from multiple payment methods (E-Wallet, Credit/Debit Card, Bank Transfer, Cash on Delivery).
- **Digital Receipt Generation**: Generates an itemized official receipt displaying Transaction ID, date, payment method, purchased items, and grand total.
- **Transaction History**: Persists all completed transactions into a local SQLite database history table, allowing users to review past sales records.

---

## Tech Stack & Architecture

- **Language**: Java
- **UI Toolkit**: Android Views, Material Components, ConstraintLayout, RecyclerView, CardView
- **Database**: SQLite (via `SQLiteOpenHelper`)
- **Architecture Pattern**: Activity-based architecture with local DAO pattern and Intent data passing.

---

## Database Schema (`ministore.db`)

1. **`users` Table**:
   - `id` (INTEGER, Primary Key, Auto-increment)
   - `username` (TEXT, Unique)
   - `password` (TEXT)

2. **`products` Table**:
   - `id` (INTEGER, Primary Key, Auto-increment)
   - `name` (TEXT)
   - `quantity` (INTEGER)
   - `price` (INTEGER)

3. **`transactions` Table**:
   - `id` (INTEGER, Primary Key, Auto-increment)
   - `trx_code` (TEXT)
   - `username` (TEXT)
   - `date` (TEXT)
   - `payment_method` (TEXT)
   - `total_price` (INTEGER)
   - `items_summary` (TEXT)

---

## Getting Started

1. Clone the repository:
   ```bash
   git clone https://github.com/Putri-mahardika/MiniStore.git
   ```
2. Open the project in **Android Studio** (Koala or newer recommended).
3. Sync Gradle and run the app on an Android Emulator or physical device (API level 24+).
