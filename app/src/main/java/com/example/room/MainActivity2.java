package com.example.room;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
private Button buttonUsers;
private Button buttonOrders;
private Button buttonProducts;
private Button buttonOrderedProducts;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
       buttonUsers = findViewById(R.id.buttonUsers);
       buttonOrders = findViewById(R.id.buttonOrders);
       buttonProducts = findViewById(R.id.buttonProducts);

       buttonOrderedProducts = findViewById(R.id.buttonOrderedProducts);
       buttonUsers.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View view) {
               Intent intent = new Intent(getApplicationContext(),MainActivity.class);
             startActivity(intent);
           }
       });
       buttonOrders.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View view) {
              Intent intent = new Intent(getApplicationContext(),Order.class);
              startActivity(intent);
           }
       });
       buttonProducts.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View view) {
               Intent intent = new Intent(getApplicationContext(),Products.class);
               startActivity(intent);
           }
       });
       buttonOrderedProducts.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View view) {
               Intent intent = new Intent(getApplicationContext(),OrderedProducts.class);
               startActivity(intent);
           }
       });
    }
}