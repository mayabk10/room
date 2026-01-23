package com.example.room;
import androidx.room.*;
@Entity
public class User {
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ",name=" + name + '\'' +
                '}';
    }

    @PrimaryKey(autoGenerate= true)
    public int id;



    @ColumnInfo(name = "UserName", defaultValue = "dani")
    public String name;

    public User(){}
    public User(String name){
        this.name = name;

    }
    public User(int id, String name){
        this.id = id;
        this.name = name;
    }
    public int getId() {
         return this.id;
    }

    public String getName() {
        return this.name;
    }
}