package com.example.room;
import androidx.room.*;

import java.util.Date;

@Entity
public class Orders {


    @Override
    public String toString(){
        return "Orders{" +
                "id=" + id +
                ",userId=" + userId + ",date=" + date + '\'' +
                '}';
    }

    @PrimaryKey(autoGenerate= true)
    public int id;

    @ColumnInfo(name = "userId", defaultValue = "0")
    public int userId;

    @ColumnInfo(name = "date", defaultValue = "00/00/00")
    public String date;

    public Orders(){}

    public Orders(int userId){
        this.userId = userId;
    }
    public  Orders(int userId,String date){
        this.userId= userId;
        this.date = date;
    }
    public Orders(int orderId, int userId,String date){
        this.id = orderId;
        this.userId = userId;
        this.date = date;
    }
}
