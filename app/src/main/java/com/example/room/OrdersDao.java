package com.example.room;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;
@Dao
public interface OrdersDao {
    @Query("SELECT * FROM orders")
    LiveData<List<Orders>> getAll();
    @Query("SELECT * FROM orders WHERE id =:id")
    Orders getName(int id);
    @Query("SELECT * FROM orders WHERE Userid =:id")
    Orders getOrderFromUser(int id);

    @Insert
    void Insert(Orders orders);

    @Delete
    void delete(Orders orders);

    @Update
    void update(Orders orders);
    @Query("DELETE FROM orders")
    void deleteAll();
}
