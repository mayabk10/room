package com.example.room;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;

import java.util.List;

public class Products extends AppCompatActivity {
private EditText editAddName;
private EditText editAddPrice;
private EditText editChangeId;
private EditText editChangeName;
private EditText editChangePrice;
private EditText editEraseId;
private Button buttonErase;
private Button buttonEraseAll;
private Button buttonChange;
private Button buttonAdd;
private TextView textView;
private Button button4;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_products);
        editAddName = findViewById(R.id.editAddName);
        editAddPrice = findViewById(R.id.editAddPrice);
        editChangeId = findViewById(R.id.editChangeId);
        editChangeName = findViewById(R.id.editChangeName);
        editChangePrice= findViewById(R.id.editChangePrice);
        editEraseId = findViewById(R.id.editEraseId);
        buttonErase = findViewById(R.id.buttonErase);
        buttonEraseAll = findViewById(R.id.buttonEraseAll);
        buttonChange = findViewById(R.id.buttonChange);
        buttonAdd = findViewById(R.id.buttonAdd);
        textView = findViewById(R.id.textView5);
        button4 = findViewById(R.id.button4);
        DB db =DB.getDatabase(this);
        ProductsDao productsDao = db.productsDao();
        OrderedProductsDao orderedProductsDao = db.orderedProductsDao();
        LiveData<List<Product>> products = productsDao.getAll();
        products.observe(this, new Observer<List<Product>>() {
            @Override
            public void onChanged(List<Product> orders) {
                textView.setText(orders.toString());
            }
        });
        button4.setOnClickListener(new View.OnClickListener() {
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
                        Product product = new Product(editAddName.getText().toString(),Integer.parseInt(editAddPrice.getText().toString()));
                        productsDao.Insert(product);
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
                        Product product = new Product(Integer.parseInt(editChangeId.getText().toString()),editChangeName.getText().toString(),Integer.parseInt(editChangePrice.getText().toString()));
                        productsDao.update(product);
                    }
                });
            }
        });
        buttonErase.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                OrderedProduct orderedProduct = orderedProductsDao.getFromProductId(Integer.parseInt(editEraseId.getText().toString()));
               if(orderedProduct==null){
                Product product = productsDao.getName(Integer.parseInt(editEraseId.getText().toString()));
                productsDao.delete(product);
                }
            }
        });
        buttonEraseAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                productsDao.deleteAll();
            }
        });

    }
}