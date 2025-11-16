package com.example.cosmeticos_mercy.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.cosmeticos_mercy.models.Product;
import com.example.cosmeticos_mercy.models.Sale;
import com.example.cosmeticos_mercy.models.SaleItem;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "CosmeticosDB";
    private static final int DATABASE_VERSION = 3;

    // Tabla de usuarios
    private static final String TABLE_USERS = "users";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_PASSWORD = "password";

    // Tabla de productos
    private static final String TABLE_PRODUCTS = "products";
    private static final String COLUMN_PRODUCT_ID = "id";
    private static final String COLUMN_PRODUCT_NAME = "name";
    private static final String COLUMN_PRODUCT_DESCRIPTION = "description";
    private static final String COLUMN_PRODUCT_PRICE = "price";
    private static final String COLUMN_PRODUCT_STOCK = "stock";

    // Tabla de ventas
    private static final String TABLE_SALES = "sales";
    private static final String COLUMN_SALE_ID = "id";
    private static final String COLUMN_SALE_CUSTOMER_NAME = "customer_name";
    private static final String COLUMN_SALE_DATE = "date";
    private static final String COLUMN_SALE_TOTAL = "total";
    private static final String COLUMN_SALE_NOTES = "notes";

    // Tabla de items de venta
    private static final String TABLE_SALE_ITEMS = "sale_items";
    private static final String COLUMN_ITEM_ID = "id";
    private static final String COLUMN_ITEM_SALE_ID = "sale_id";
    private static final String COLUMN_ITEM_PRODUCT_ID = "product_id";
    private static final String COLUMN_ITEM_PRODUCT_NAME = "product_name";
    private static final String COLUMN_ITEM_QUANTITY = "quantity";
    private static final String COLUMN_ITEM_PRICE = "price";
    private static final String COLUMN_ITEM_SUBTOTAL = "subtotal";

    // SQL para crear la tabla de usuarios
    private static final String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + " (" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_USERNAME + " TEXT NOT NULL UNIQUE, " +
            COLUMN_EMAIL + " TEXT NOT NULL UNIQUE, " +
            COLUMN_PASSWORD + " TEXT NOT NULL" +
            ")";

    // SQL para crear la tabla de productos
    private static final String CREATE_PRODUCTS_TABLE = "CREATE TABLE " + TABLE_PRODUCTS + " (" +
            COLUMN_PRODUCT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_PRODUCT_NAME + " TEXT NOT NULL, " +
            COLUMN_PRODUCT_DESCRIPTION + " TEXT, " +
            COLUMN_PRODUCT_PRICE + " REAL NOT NULL, " +
            COLUMN_PRODUCT_STOCK + " INTEGER NOT NULL" +
            ")";

    // SQL para crear la tabla de ventas
    private static final String CREATE_SALES_TABLE = "CREATE TABLE " + TABLE_SALES + " (" +
            COLUMN_SALE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_SALE_CUSTOMER_NAME + " TEXT NOT NULL, " +
            COLUMN_SALE_DATE + " TEXT NOT NULL, " +
            COLUMN_SALE_TOTAL + " REAL NOT NULL, " +
            COLUMN_SALE_NOTES + " TEXT" +
            ")";

    // SQL para crear la tabla de items de venta
    private static final String CREATE_SALE_ITEMS_TABLE = "CREATE TABLE " + TABLE_SALE_ITEMS + " (" +
            COLUMN_ITEM_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_ITEM_SALE_ID + " INTEGER NOT NULL, " +
            COLUMN_ITEM_PRODUCT_ID + " INTEGER NOT NULL, " +
            COLUMN_ITEM_PRODUCT_NAME + " TEXT NOT NULL, " +
            COLUMN_ITEM_QUANTITY + " INTEGER NOT NULL, " +
            COLUMN_ITEM_PRICE + " REAL NOT NULL, " +
            COLUMN_ITEM_SUBTOTAL + " REAL NOT NULL, " +
            "FOREIGN KEY(" + COLUMN_ITEM_SALE_ID + ") REFERENCES " + TABLE_SALES + "(" + COLUMN_SALE_ID + "), " +
            "FOREIGN KEY(" + COLUMN_ITEM_PRODUCT_ID + ") REFERENCES " + TABLE_PRODUCTS + "(" + COLUMN_PRODUCT_ID + ")" +
            ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_USERS_TABLE);
        db.execSQL(CREATE_PRODUCTS_TABLE);
        db.execSQL(CREATE_SALES_TABLE);
        db.execSQL(CREATE_SALE_ITEMS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SALE_ITEMS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SALES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTS);
        onCreate(db);
    }

    // Registrar un nuevo usuario
    public boolean registerUser(String username, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, username);
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_PASSWORD, password);

        long result = db.insert(TABLE_USERS, null, values);
        db.close();
        return result != -1;
    }

    // Verificar si el usuario existe
    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_ID};
        String selection = COLUMN_USERNAME + " = ? AND " + COLUMN_PASSWORD + " = ?";
        String[] selectionArgs = {username, password};

        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs,
                null, null, null);

        int count = cursor.getCount();
        cursor.close();
        db.close();
        return count > 0;
    }

    // Verificar si el email existe
    public boolean checkEmailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_ID};
        String selection = COLUMN_EMAIL + " = ?";
        String[] selectionArgs = {email};

        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs,
                null, null, null);

        int count = cursor.getCount();
        cursor.close();
        db.close();
        return count > 0;
    }

    // Verificar si el username existe
    public boolean checkUsernameExists(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_ID};
        String selection = COLUMN_USERNAME + " = ?";
        String[] selectionArgs = {username};

        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs,
                null, null, null);

        int count = cursor.getCount();
        cursor.close();
        db.close();
        return count > 0;
    }

    // ==================== MÉTODOS PARA PRODUCTOS ====================

    // Crear un nuevo producto
    public long addProduct(String name, String description, double price, int stock) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PRODUCT_NAME, name);
        values.put(COLUMN_PRODUCT_DESCRIPTION, description);
        values.put(COLUMN_PRODUCT_PRICE, price);
        values.put(COLUMN_PRODUCT_STOCK, stock);

        long result = db.insert(TABLE_PRODUCTS, null, values);
        db.close();
        return result;
    }

    // Obtener todos los productos
    public List<Product> getAllProducts() {
        List<Product> productList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_PRODUCTS + " ORDER BY " + COLUMN_PRODUCT_ID + " DESC";

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Product product = new Product();
                product.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_ID)));
                product.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_NAME)));
                product.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_DESCRIPTION)));
                product.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_PRICE)));
                product.setStock(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_STOCK)));
                productList.add(product);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return productList;
    }

    // Obtener un producto por ID
    public Product getProduct(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_PRODUCTS, null, COLUMN_PRODUCT_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null, null);

        Product product = null;
        if (cursor != null && cursor.moveToFirst()) {
            product = new Product();
            product.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_ID)));
            product.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_NAME)));
            product.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_DESCRIPTION)));
            product.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_PRICE)));
            product.setStock(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_STOCK)));
            cursor.close();
        }

        db.close();
        return product;
    }

    // Actualizar un producto
    public int updateProduct(int id, String name, String description, double price, int stock) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PRODUCT_NAME, name);
        values.put(COLUMN_PRODUCT_DESCRIPTION, description);
        values.put(COLUMN_PRODUCT_PRICE, price);
        values.put(COLUMN_PRODUCT_STOCK, stock);

        int result = db.update(TABLE_PRODUCTS, values, COLUMN_PRODUCT_ID + " = ?",
                new String[]{String.valueOf(id)});
        db.close();
        return result;
    }

    // Eliminar un producto
    public void deleteProduct(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_PRODUCTS, COLUMN_PRODUCT_ID + " = ?",
                new String[]{String.valueOf(id)});
        db.close();
    }

    // Buscar productos por nombre
    public List<Product> searchProducts(String keyword) {
        List<Product> productList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String selectQuery = "SELECT * FROM " + TABLE_PRODUCTS +
                " WHERE " + COLUMN_PRODUCT_NAME + " LIKE ? OR " +
                COLUMN_PRODUCT_DESCRIPTION + " LIKE ?";
        String searchPattern = "%" + keyword + "%";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{searchPattern, searchPattern});

        if (cursor.moveToFirst()) {
            do {
                Product product = new Product();
                product.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_ID)));
                product.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_NAME)));
                product.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_DESCRIPTION)));
                product.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_PRICE)));
                product.setStock(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_STOCK)));
                productList.add(product);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return productList;
    }

    // ==================== MÉTODOS PARA VENTAS ====================

    // Crear una nueva venta con items
    public long addSale(Sale sale, List<SaleItem> items) {
        SQLiteDatabase db = this.getWritableDatabase();
        long saleId = -1;

        try {
            db.beginTransaction();

            // Insertar venta
            ContentValues saleValues = new ContentValues();
            saleValues.put(COLUMN_SALE_CUSTOMER_NAME, sale.getCustomerName());
            saleValues.put(COLUMN_SALE_DATE, sale.getDate());
            saleValues.put(COLUMN_SALE_TOTAL, sale.getTotal());
            saleValues.put(COLUMN_SALE_NOTES, sale.getNotes());

            saleId = db.insert(TABLE_SALES, null, saleValues);

            if (saleId != -1) {
                // Insertar items de la venta
                for (SaleItem item : items) {
                    ContentValues itemValues = new ContentValues();
                    itemValues.put(COLUMN_ITEM_SALE_ID, saleId);
                    itemValues.put(COLUMN_ITEM_PRODUCT_ID, item.getProductId());
                    itemValues.put(COLUMN_ITEM_PRODUCT_NAME, item.getProductName());
                    itemValues.put(COLUMN_ITEM_QUANTITY, item.getQuantity());
                    itemValues.put(COLUMN_ITEM_PRICE, item.getPrice());
                    itemValues.put(COLUMN_ITEM_SUBTOTAL, item.getSubtotal());

                    db.insert(TABLE_SALE_ITEMS, null, itemValues);

                    // Actualizar stock del producto
                    updateProductStock(item.getProductId(), -item.getQuantity(), db);
                }
                db.setTransactionSuccessful();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.endTransaction();
        }

        db.close();
        return saleId;
    }

    // Actualizar stock del producto
    private void updateProductStock(int productId, int quantityChange, SQLiteDatabase db) {
        String query = "UPDATE " + TABLE_PRODUCTS + " SET " + COLUMN_PRODUCT_STOCK + " = " +
                COLUMN_PRODUCT_STOCK + " + ? WHERE " + COLUMN_PRODUCT_ID + " = ?";
        db.execSQL(query, new Object[]{quantityChange, productId});
    }

    // Obtener todas las ventas
    public List<Sale> getAllSales() {
        List<Sale> saleList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SALES + " ORDER BY " + COLUMN_SALE_ID + " DESC";

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Sale sale = new Sale();
                sale.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SALE_ID)));
                sale.setCustomerName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SALE_CUSTOMER_NAME)));
                sale.setDate(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SALE_DATE)));
                sale.setTotal(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_SALE_TOTAL)));
                sale.setNotes(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SALE_NOTES)));
                saleList.add(sale);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return saleList;
    }

    // Obtener una venta por ID
    public Sale getSale(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_SALES, null, COLUMN_SALE_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null, null);

        Sale sale = null;
        if (cursor != null && cursor.moveToFirst()) {
            sale = new Sale();
            sale.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SALE_ID)));
            sale.setCustomerName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SALE_CUSTOMER_NAME)));
            sale.setDate(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SALE_DATE)));
            sale.setTotal(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_SALE_TOTAL)));
            sale.setNotes(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SALE_NOTES)));
            cursor.close();
        }

        db.close();
        return sale;
    }

    // Obtener items de una venta
    public List<SaleItem> getSaleItems(int saleId) {
        List<SaleItem> items = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_SALE_ITEMS, null, COLUMN_ITEM_SALE_ID + "=?",
                new String[]{String.valueOf(saleId)}, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                SaleItem item = new SaleItem();
                item.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ITEM_ID)));
                item.setSaleId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ITEM_SALE_ID)));
                item.setProductId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ITEM_PRODUCT_ID)));
                item.setProductName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ITEM_PRODUCT_NAME)));
                item.setQuantity(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ITEM_QUANTITY)));
                item.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_ITEM_PRICE)));
                item.setSubtotal(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_ITEM_SUBTOTAL)));
                items.add(item);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return items;
    }

    // Eliminar una venta y sus items
    public void deleteSale(int id) {
        SQLiteDatabase db = this.getWritableDatabase();

        try {
            db.beginTransaction();

            // Obtener items para restaurar stock
            List<SaleItem> items = getSaleItems(id);
            for (SaleItem item : items) {
                updateProductStock(item.getProductId(), item.getQuantity(), db);
            }

            // Eliminar items de la venta
            db.delete(TABLE_SALE_ITEMS, COLUMN_ITEM_SALE_ID + " = ?",
                    new String[]{String.valueOf(id)});

            // Eliminar venta
            db.delete(TABLE_SALES, COLUMN_SALE_ID + " = ?",
                    new String[]{String.valueOf(id)});

            db.setTransactionSuccessful();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.endTransaction();
        }

        db.close();
    }

    // Buscar ventas por nombre de cliente
    public List<Sale> searchSales(String keyword) {
        List<Sale> saleList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String selectQuery = "SELECT * FROM " + TABLE_SALES +
                " WHERE " + COLUMN_SALE_CUSTOMER_NAME + " LIKE ?";
        String searchPattern = "%" + keyword + "%";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{searchPattern});

        if (cursor.moveToFirst()) {
            do {
                Sale sale = new Sale();
                sale.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SALE_ID)));
                sale.setCustomerName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SALE_CUSTOMER_NAME)));
                sale.setDate(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SALE_DATE)));
                sale.setTotal(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_SALE_TOTAL)));
                sale.setNotes(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SALE_NOTES)));
                saleList.add(sale);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return saleList;
    }
}

