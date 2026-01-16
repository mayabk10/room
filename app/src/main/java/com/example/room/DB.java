package com.example.room;
import android.content.Context;

import androidx.room.*;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import kotlin.jvm.Synchronized;

@Database(entities = {User.class,Orders.class,Product.class,OrderedProduct.class},version = 1)
public abstract class DB extends RoomDatabase {
    private static final int NUMBER_OF_THREADS = 5;
    public static final ExecutorService dataBaseWriteExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public abstract UserDao userDao();
    public abstract  OrdersDao ordersDao();
    public abstract ProductsDao productsDao();
    public abstract OrderedProductsDao orderedProductsDao();
    private static volatile DB INSTANCE;

    public static DB getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (DB.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(), DB.class, "myDB").allowMainThreadQueries().build();
                }
            }
        }
        return INSTANCE;
    }



}
