package com.mobappdev.ministore;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ministore.db";
    private static final int DATABASE_VERSION = 3;

    public static final String TABLE_USERS = "users";
    public static final String COLUMN_USER_ID = "id";
    public static final String COLUMN_USER_USERNAME = "username";
    public static final String COLUMN_USER_PASSWORD = "password";

    public static final String TABLE_PRODUCTS = "products";
    public static final String COLUMN_PRODUCT_ID = "id";
    public static final String COLUMN_PRODUCT_NAME = "name";
    public static final String COLUMN_PRODUCT_QUANTITY = "quantity";
    public static final String COLUMN_PRODUCT_PRICE = "price";

    public static final String TABLE_TRANSACTIONS = "transactions";
    public static final String COLUMN_TRX_ID_PK = "id";
    public static final String COLUMN_TRX_CODE = "trx_code";
    public static final String COLUMN_TRX_USERNAME = "username";
    public static final String COLUMN_TRX_DATE = "date";
    public static final String COLUMN_TRX_PAYMENT = "payment_method";
    public static final String COLUMN_TRX_TOTAL = "total_price";
    public static final String COLUMN_TRX_ITEMS = "items_summary";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUsersTable = "CREATE TABLE " + TABLE_USERS + " ("
                + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_USER_USERNAME + " TEXT UNIQUE, "
                + COLUMN_USER_PASSWORD + " TEXT)";
        db.execSQL(createUsersTable);

        String createProductsTable = "CREATE TABLE " + TABLE_PRODUCTS + " ("
                + COLUMN_PRODUCT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_PRODUCT_NAME + " TEXT, "
                + COLUMN_PRODUCT_QUANTITY + " INTEGER, "
                + COLUMN_PRODUCT_PRICE + " INTEGER)";
        db.execSQL(createProductsTable);

        String createTransactionsTable = "CREATE TABLE " + TABLE_TRANSACTIONS + " ("
                + COLUMN_TRX_ID_PK + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_TRX_CODE + " TEXT, "
                + COLUMN_TRX_USERNAME + " TEXT, "
                + COLUMN_TRX_DATE + " TEXT, "
                + COLUMN_TRX_PAYMENT + " TEXT, "
                + COLUMN_TRX_TOTAL + " INTEGER, "
                + COLUMN_TRX_ITEMS + " TEXT)";
        db.execSQL(createTransactionsTable);

        insertInitialProduct(db, "Oranges", 5, 10000);
        insertInitialProduct(db, "Apples", 10, 15000);
        insertInitialProduct(db, "Bananas", 8, 12000);
        insertInitialProduct(db, "Milk", 15, 20000);
        insertInitialProduct(db, "Bread", 20, 8000);

        ContentValues defaultUser = new ContentValues();
        defaultUser.put(COLUMN_USER_USERNAME, "admin");
        defaultUser.put(COLUMN_USER_PASSWORD, "admin");
        db.insert(TABLE_USERS, null, defaultUser);
    }

    private void insertInitialProduct(SQLiteDatabase db, String name, int quantity, int price) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_PRODUCT_NAME, name);
        values.put(COLUMN_PRODUCT_QUANTITY, quantity);
        values.put(COLUMN_PRODUCT_PRICE, price);
        db.insert(TABLE_PRODUCTS, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TRANSACTIONS);
        onCreate(db);
    }

    public boolean registerUser(String username, String password) {
        if (checkUsernameExists(username)) {
            Log.d("MiniStoreDB", "Registration failed: Username already exists -> " + username);
            return false;
        }
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_USERNAME, username);
        values.put(COLUMN_USER_PASSWORD, password);

        long result = db.insert(TABLE_USERS, null, values);
        boolean success = result != -1;
        Log.d("MiniStoreDB", "Registration result (" + success + ") for username: " + username);
        return success;
    }

    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_USERS + " WHERE "
                + COLUMN_USER_USERNAME + " = ? AND " + COLUMN_USER_PASSWORD + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{username, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        Log.d("MiniStoreDB", "Check login (exists=" + exists + ") for username: [" + username + "]");
        return exists;
    }

    public boolean checkUsernameExists(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_USERS + " WHERE " + COLUMN_USER_USERNAME + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{username});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public List<Product> getAllProducts() {
        List<Product> productList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_PRODUCTS;
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_NAME));
                int quantity = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_QUANTITY));
                int price = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_PRICE));

                Product product = new Product(id, name, quantity, price);
                productList.add(product);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return productList;
    }

    public boolean updateProductQuantity(int productId, int newQuantity) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PRODUCT_QUANTITY, newQuantity);

        int rows = db.update(TABLE_PRODUCTS, values, COLUMN_PRODUCT_ID + " = ?", new String[]{String.valueOf(productId)});
        return rows > 0;
    }

    public boolean addTransaction(String trxCode, String username, String date, String paymentMethod, int totalPrice, String itemsSummary) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TRX_CODE, trxCode);
        values.put(COLUMN_TRX_USERNAME, username != null ? username : "Guest");
        values.put(COLUMN_TRX_DATE, date);
        values.put(COLUMN_TRX_PAYMENT, paymentMethod);
        values.put(COLUMN_TRX_TOTAL, totalPrice);
        values.put(COLUMN_TRX_ITEMS, itemsSummary);

        long result = db.insert(TABLE_TRANSACTIONS, null, values);
        Log.d("MiniStoreDB", "Inserted transaction " + trxCode + " result=" + (result != -1));
        return result != -1;
    }

    public List<Transaction> getAllTransactions() {
        List<Transaction> transactionList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_TRANSACTIONS + " ORDER BY " + COLUMN_TRX_ID_PK + " DESC";
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_TRX_ID_PK));
                String trxCode = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TRX_CODE));
                String username = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TRX_USERNAME));
                String date = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TRX_DATE));
                String paymentMethod = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TRX_PAYMENT));
                int totalPrice = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_TRX_TOTAL));
                String itemsSummary = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TRX_ITEMS));

                Transaction transaction = new Transaction(id, trxCode, username, date, paymentMethod, totalPrice, itemsSummary);
                transactionList.add(transaction);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return transactionList;
    }
}
