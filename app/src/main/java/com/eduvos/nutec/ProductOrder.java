package com.eduvos.nutec;

import com.google.gson.annotations.SerializedName;
import java.util.Date;

// This class represents a single object from your JSON array
public class ProductOrder {
    // Using @SerializedName to map the JSON key to the Java field
    @SerializedName("sku")
    private int sku;

    @SerializedName("sku_description")
    private String skuDescription;

    @SerializedName("litres")
    private int litres;


    ////coded this out because we only need info on the products////
//    private int daysBetweenOrders;
//    private double averageDailyUse;
//    private String userCode;
//    private String orderDate;


    //SETTERS
    public void setSku(int sku) {
        this.sku = sku;
    }

    public void setSkuDescription(String skuDescription) {
        this.skuDescription = skuDescription;
    }

    public void setLitres(int litres) {
        this.litres = litres;
    }

    //GETTERS

    public int getSku() {
        return sku;
    }

    public String getSkuDescription() {
        return skuDescription;
    }

    public int getLitres() {
        return litres;
    }
}

