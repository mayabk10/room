package com.example.room;
import androidx.room.*;

import java.util.Date;
@Entity
public class OrderedProduct {
    @Override
    public String toString(){
        return "OrderedProducts{" +
                "id=" + id +
                ",orderId=" + orderId + ",productId=" + productId + ",productAmounts" + productAmount + '\'' +
                '}';
    }

    @PrimaryKey(autoGenerate= true)
    public int id;

    @ColumnInfo(name = "orderId", defaultValue = "0")
    public int orderId;

    @ColumnInfo(name = "productAmount", defaultValue = "0")
    public int productAmount;
    @ColumnInfo(name = "productId", defaultValue = "0")
    public int productId;
    public OrderedProduct(){}

    public OrderedProduct(int productAmount) {
        this.productAmount = productAmount;
    }

    public OrderedProduct(int orderId, int productAmount, int productId) {
        this.orderId = orderId;
        this.productAmount = productAmount;
        this.productId = productId;
    }
}

