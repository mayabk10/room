package com.example.room;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;
@Dao
public interface OrderedProductsDao {
    @Query("SELECT * FROM orderedproduct")
    LiveData<List<OrderedProduct>> getAll();
    @Query("SELECT * FROM orderedproduct WHERE id =:id")
    OrderedProduct getName(int id);
    @Query("DELETE  FROM orderedproduct WHERE orderId=:id")
    void deleteFromOrderId(int id);
    @Query("SELECT * FROM orderedproduct WHERE orderId=:id1 AND productId=:id2")
    OrderedProduct getFromIds(int id1,int id2);
    @Query("SELECT * FROM orderedproduct WHERE productId=:id")
    OrderedProduct getFromProductId(int id);
    @Insert
    void Insert(OrderedProduct orderedProduct);

    @Delete
    void delete(OrderedProduct orderedProduct);

    @Update
    void update(OrderedProduct orderedProduct);
    @Query("DELETE FROM orderedproduct")
    void deleteAll();
}
