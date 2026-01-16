package com.example.room;
import androidx.room.*;

import java.util.Date;
@Entity
public class Product {
    @Override
    public String toString() {
        return "Products{" +
                "id=" + id +
                ",name=" + name +  ",price=" + price + '\'' +
                '}';
    }
    @PrimaryKey(autoGenerate= true)
    public int id;

    @ColumnInfo(name = "name", defaultValue = "aa")
    public String name;
    @ColumnInfo(name = "price", defaultValue = "0")
    public int price;
    public Product(){

    }
    public Product(String name,int price){
        this.name = name;
        this.price = price;

    }



    public Product(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}
