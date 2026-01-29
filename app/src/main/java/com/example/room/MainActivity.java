package com.example.room;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.NoCopySpan;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.ItemTouchHelper;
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
        private EditText search;

        private Button button;
    private RecyclerView customerRc;
    private UserAdapter userAdapter;
private MediatorLiveData<List<User>> userMediatorLiveData = new MediatorLiveData<>();
private LiveData<List<User>> currentLiveData;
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
        search = findViewById(R.id.search);
        editEraseId = findViewById(R.id.editEraseId);
        button = findViewById(R.id.button);
        customerRc= findViewById(R.id.recyclerView);
        customerRc.setLayoutManager(new LinearLayoutManager(this));
        userAdapter = new UserAdapter(new ArrayList<>(), new UserAdapter.OnUserClickListener() {
            @Override
            public void onUserClick(User user) {
                int id = user.getId();
                String name = user.getName();
                editChangeName.setText(name);
                editChangeId.setText(String.valueOf(id));
                editEraseId.setText(String.valueOf(id));
            }
        });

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
        currentLiveData = userDao.getFromName("");
        userMediatorLiveData.observe(this, new Observer<List<User>>() {
            @Override
            public void onChanged(List<User> users) {
                userAdapter.setUsers(users);
            }
        });
        userMediatorLiveData.addSource(currentLiveData, new Observer<List<User>>() {
            @Override
            public void onChanged(List<User> users) {
                userMediatorLiveData.setValue(users);
            }
        });
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                db.dataBaseWriteExecutor.execute(new Runnable(){
                    @Override
                    public void run() {
                        List<User> users = userAdapter.getUsers();
                        User user = users.get(viewHolder.getAbsoluteAdapterPosition());
                        userDao.delete(user);
                    }
                });
            }

        });
            itemTouchHelper.attachToRecyclerView(customerRc);
            search.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                String name = s.toString();
                userMediatorLiveData.removeSource(currentLiveData);
                currentLiveData= userDao.getFromName(name);
                userMediatorLiveData.addSource(currentLiveData, new Observer<List<User>>() {
                    @Override
                    public void onChanged(List<User> users) {
                        userMediatorLiveData.setValue(users);
                    }
                });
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