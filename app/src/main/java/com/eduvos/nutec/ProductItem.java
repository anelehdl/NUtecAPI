package com.eduvos.nutec;

public class ProductItem implements ListItem {
    private String name;
    private double price;
    // You could add other fields like an image URL, SKU, etc.

    public ProductItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public int getItemType() {
        return TYPE_PRODUCT;
    }
}

