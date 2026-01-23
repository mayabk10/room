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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
        private Button buttonAdd;
        private Button buttonErase;
        private Button buttonEraseAll;
        private Button buttonChange;
        private EditText editAddName;
        private EditText editChangeName;
        private EditText editChangeId;
        private EditText editEraseId;

        private Button button ;
    private RecyclerView customerRc;
    private UserAdapter userAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        buttonAdd = findViewById(R.id.buttonAdd);
        buttonChange= findViewById(R.id.buttonChange);
        buttonErase=findViewById(R.id.buttonErase);
        buttonEraseAll= findViewById(R.id.buttonEraseAll);
        editAddName= findViewById(R.id.editAddName);
        editChangeName = findViewById(R.id.editChangeName);
        editChangeId = findViewById(R.id.editChangeId);

        editEraseId = findViewById(R.id.editEraseId);
        button = findViewById(R.id.button);
        customerRc= findViewById(R.id.recyclerView);
        customerRc.setLayoutManager(new LinearLayoutManager(this));
        userAdapter = new UserAdapter(new ArrayList<>());

        customerRc.setAdapter(userAdapter);
        DB db =DB.getDatabase(this);
        UserDao userDao = db.userDao();
        OrdersDao ordersDao = db.ordersDao();
        LiveData<List<User>> users = userDao.getAll();
        users.observe(this, new Observer<List<User>>() {
            @Override
            public void onChanged(List<User> users) {
                userAdapter.setUsers(users);
            }
        });
        button.setOnClickListener(new View.OnClickListener() {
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
                       User user = new User(editAddName.getText().toString());
                       userDao.Insert(user);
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
                        User user = new User(Integer.parseInt(editChangeId.getText().toString()),editChangeName.getText().toString());
                        userDao.update(user);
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
                        Orders orders = ordersDao.getOrderFromUser(Integer.parseInt(editEraseId.getText().toString()));
                        if(orders==null){
                        User user = userDao.getName(Integer.parseInt(editEraseId.getText().toString()));
                        userDao.delete(user);
                        }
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
                        userDao.deleteAll();
                    }
                });
            }
        });

    }
}