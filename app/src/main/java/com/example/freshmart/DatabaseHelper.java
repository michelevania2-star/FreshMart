package com.example.freshmart;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "FreshMart.db";
    private static final int DATABASE_VERSION = 1;

    // Table Customers
    private static final String TABLE_CUSTOMERS = "customers";
    private static final String COL_CUST_ID = "id";
    private static final String COL_CUST_NAME = "full_name";
    private static final String COL_CUST_EMAIL = "email";
    private static final String COL_CUST_PASS = "password";

    // Table Products
    private static final String TABLE_PRODUCTS = "products";
    private static final String COL_PROD_ID = "id";
    private static final String COL_PROD_NAME = "name";
    private static final String COL_PROD_STOCK = "stock";
    private static final String COL_PROD_PRICE = "price";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createCustomersTable = "CREATE TABLE " + TABLE_CUSTOMERS + " (" +
                COL_CUST_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_CUST_NAME + " TEXT, " +
                COL_CUST_EMAIL + " TEXT UNIQUE, " +
                COL_CUST_PASS + " TEXT)";

        String createProductsTable = "CREATE TABLE " + TABLE_PRODUCTS + " (" +
                COL_PROD_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_PROD_NAME + " TEXT, " +
                COL_PROD_STOCK + " INTEGER, " +
                COL_PROD_PRICE + " REAL)";

        db.execSQL(createCustomersTable);
        db.execSQL(createProductsTable);

        // Seed initial product data
        insertInitialProduct(db, "Orange", 5, 2.50);
        insertInitialProduct(db, "Apple", 12, 3.00);
        insertInitialProduct(db, "Banana", 8, 1.50);
        insertInitialProduct(db, "Mango", 6, 4.00);
        insertInitialProduct(db, "Watermelon", 4, 6.50);
    }

    private void insertInitialProduct(SQLiteDatabase db, String name, int stock, double price) {
        ContentValues values = new ContentValues();
        values.put(COL_PROD_NAME, name);
        values.put(COL_PROD_STOCK, stock);
        values.put(COL_PROD_PRICE, price);
        db.insert(TABLE_PRODUCTS, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTS);
        onCreate(db);
    }

    // Register Customer
    public boolean registerCustomer(String fullName, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_CUST_NAME, fullName);
        values.put(COL_CUST_EMAIL, email);
        values.put(COL_CUST_PASS, password);

        long result = db.insert(TABLE_CUSTOMERS, null, values);
        return result != -1;
    }

    // Login Customer
    public boolean checkCustomerLogin(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_CUSTOMERS +
                        " WHERE " + COL_CUST_EMAIL + "=? AND " + COL_CUST_PASS + "=?",
                new String[]{email, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // Get All Products
    public List<Product> getAllProducts() {
        List<Product> productList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PRODUCTS, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_PROD_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_PROD_NAME));
                int stock = cursor.getInt(cursor.getColumnIndexOrThrow(COL_PROD_STOCK));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PROD_PRICE));
                productList.add(new Product(id, name, stock, price));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return productList;
    }

    // Deduct Stock After Checkout
    public void updateProductStock(int productId, int newStock) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_PROD_STOCK, newStock);
        db.update(TABLE_PRODUCTS, values, COL_PROD_ID + "=?", new String[]{String.valueOf(productId)});
    }
}