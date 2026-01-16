package com.example.room;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;

import java.util.List;

public class OrderedProducts extends AppCompatActivity {
private EditText editAddProductId;
private EditText editAddOrderId;
private EditText editChangeProductId;
private EditText editChangeOrderId;
private EditText editAddProductAmount;
private EditText editChangeProductAmount;
private EditText editEraseOrderId;
private EditText getEditEraseProductId;
private Button buttonErase;
private Button buttonEraseAll;
private Button buttonChange;
private Button buttonAdd;
private TextView textView;
private Button button3;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ordered_products);
        editAddProductId = findViewById(R.id.editAddProductId);
        editAddOrderId = findViewById(R.id.editAddOrderId);
        editChangeProductId = findViewById(R.id.editChangeProductId);
        editChangeOrderId = findViewById(R.id.editChangeOrderId);
        editAddProductAmount = findViewById(R.id.AddProductAmount);
        editChangeProductAmount = findViewById(R.id.editChangeProductAmount);
        editEraseOrderId = findViewById(R.id.editEraseOrderId);
        getEditEraseProductId = findViewById(R.id.editEraseProductId);
        buttonErase = findViewById(R.id.buttonErase);
        buttonEraseAll = findViewById(R.id.buttonEraseAll);
        buttonChange = findViewById(R.id.buttonChange);
        buttonAdd = findViewById(R.id.buttonAdd);
        textView = findViewById(R.id.textView10);
        button3 = findViewById(R.id.button3);
        DB db =DB.getDatabase(this);
        OrdersDao ordersDao = db.ordersDao();
        ProductsDao productsDao = db.productsDao();
         OrderedProductsDao orderedProductsDao = db.orderedProductsDao();
        LiveData<List<OrderedProduct>> orderedProducts = orderedProductsDao.getAll();
        orderedProducts.observe(this, new Observer<List<OrderedProduct>>() {
            @Override
            public void onChanged(List<OrderedProduct> orders) {
                textView.setText(orders.toString());
            }
        });
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), MainActivity2.class);
                startActivity(intent);
            }
        });
        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                db.dataBaseWriteExecutor.execute(new Runnable() {
                    @Override
                    public void run() {
                        Orders orders = ordersDao.getName(Integer.parseInt(editAddOrderId.getText().toString()));
                        Product product = productsDao.getName(Integer.parseInt(editAddProductId.getText().toString()));
                        if(orders!=null&&product!=null){
                        OrderedProduct orderedProduct = new OrderedProduct(Integer.parseInt(editAddOrderId.getText().toString()),Integer.parseInt(editAddProductAmount.getText().toString()),Integer.parseInt(editAddProductId.getText().toString()));
                        orderedProductsDao.Insert(orderedProduct);}
                    }
                });

            }
        });
        buttonChange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                db.dataBaseWriteExecutor.execute(new Runnable(){
                    @Override
                    public void run(){
                        Orders orders = ordersDao.getName(Integer.parseInt(editChangeOrderId.getText().toString()));
                        Product product = productsDao.getName(Integer.parseInt(editChangeProductId.getText().toString()));
                        if(orders!=null&&product!=null){
                        OrderedProduct orderedProduct = new OrderedProduct(Integer.parseInt(editChangeProductAmount.getText().toString()));
                        orderedProductsDao.update(orderedProduct);}
                    }
                });
            }
        });
        buttonErase.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                OrderedProduct orderedProduct =orderedProductsDao.getFromIds(Integer.parseInt(editEraseOrderId.getText().toString()),Integer.parseInt(getEditEraseProductId.getText().toString()));
                orderedProductsDao.delete(orderedProduct);
            }
        });
        buttonEraseAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                db.dataBaseWriteExecutor.execute(new Runnable(){
                    @Override
                    public void run(){
                        orderedProductsDao.deleteAll();
                    }
                });
            }
        });
    }
}