package com.example.room;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;
@Dao
public interface ProductsDao {
    @Query("SELECT * FROM product")
    LiveData<List<Product>> getAll();
    @Query("SELECT * FROM product WHERE id =:id")
    Product getName(int id);
    @Insert
    void Insert(Product product);

    @Delete
    void delete(Product product);

    @Update
    void update(Product product);
    @Query("DELETE FROM product")
    void deleteAll();
}
