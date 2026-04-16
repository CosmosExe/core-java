package com.xworkz.amazonapp.products;

public class Product {
    private int productId;
    private String productName;
    private String manufacturingDate;
    private int cost;
    private String seller;
    private int warrantyYears;
    private boolean hasWarrantyExpired;
    private String originCountry;

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setManufacturingDate(String manufacturingDate) {
        this.manufacturingDate = manufacturingDate;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public void setSeller(String seller) {
        this.seller = seller;
    }

    public void setWarrantyYears(int warrantyYears) {
        this.warrantyYears = warrantyYears;
    }

    public void setHasWarrantyExpired(boolean hasWarrantyExpired) {
        this.hasWarrantyExpired = hasWarrantyExpired;
    }

    public void setOriginCountry(String originCountry) {
        this.originCountry = originCountry;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getManufacturingDate() {
        return manufacturingDate;
    }

    public int getCost() {
        return cost;
    }

    public String getSeller() {
        return seller;
    }

    public int getWarrantyYears() {
        return warrantyYears;
    }

    public boolean getHasWarrantyExpired(){
        return hasWarrantyExpired;
    }

    public String getOriginCountry() {
        return originCountry;
    }
}
