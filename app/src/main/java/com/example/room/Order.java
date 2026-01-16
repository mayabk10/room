package com.example.room;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;

import java.util.Calendar;
import java.util.List;

public class Order extends AppCompatActivity {
private EditText editAddUserId;
private EditText editChangeOrderId;
private EditText editChangeUserId;
private EditText editEraseId;
private Button buttonErase;
private Button buttonEraseAll;
private Button buttonChangeDate;
private Button buttonChange;
private Button buttonAddDate;
private Button buttonAdd;
private TextView textView;
private Button button2;
    long dateFromAddDatePicker;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);
      editAddUserId = findViewById(R.id.editAddUserId);
      editChangeOrderId = findViewById(R.id.editChangeOrderId);
      editChangeUserId = findViewById(R.id.editChangeUserId);
      editEraseId = findViewById(R.id.editEraseId);
      buttonErase = findViewById(R.id.buttonErase);
      buttonEraseAll = findViewById(R.id.buttonEraseAll);
      buttonChangeDate = findViewById(R.id.buttonChangeDate);
      buttonChange = findViewById(R.id.buttonChange);
      buttonAddDate = findViewById(R.id.buttonAddDate);
        textView = findViewById(R.id.textView4);
        buttonAdd = findViewById(R.id.buttonAdd);
        button2 = findViewById(R.id.button2);
        DB db =DB.getDatabase(this);
        UserDao userDao = db.userDao();
        OrdersDao ordersDao = db.ordersDao();
        OrderedProductsDao orderedProductsDao = db.orderedProductsDao();
        LiveData<List<Orders>> users = ordersDao.getAll();
        users.observe(this, new Observer<List<Orders>>() {
            @Override
            public void onChanged(List<Orders> orders) {
                textView.setText(orders.toString());
            }
        });
        button2.setOnClickListener(new View.OnClickListener() {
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
                        User user = userDao.getName(Integer.parseInt(editAddUserId.getText().toString()));
                        if(user!=null){
                        Orders orders = new Orders();
                        ordersDao.Insert(orders);
                    }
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
                        User user = userDao.getName(Integer.parseInt(editChangeUserId.getText().toString()));
                        if(user!=null){
                        Orders orders = new Orders(Integer.parseInt(editChangeOrderId.getText().toString()),Integer.parseInt(editChangeUserId.getText().toString()));
                        ordersDao.update(orders);
                    }
                    }
                });
            }
        });

        buttonErase.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                db.dataBaseWriteExecutor.execute(new Runnable(){
                    @Override
                    public void run(){
                        Orders orders = ordersDao.getName(Integer.parseInt(editEraseId.getText().toString()));
                        ordersDao.delete(orders);
                        orderedProductsDao.deleteFromOrderId(Integer.parseInt(editEraseId.getText().toString()));
                    }
                });
            }
        });
        buttonEraseAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                db.dataBaseWriteExecutor.execute(new Runnable(){
                    @Override
                    public void run(){
                        ordersDao.deleteAll();
                    }
                });
            }
        });


    }
}