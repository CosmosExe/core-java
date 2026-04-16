package com.xworkz.amazonapp.amazon;

import com.xworkz.amazonapp.products.Product;

public class Amazon {
    Product product[] = new Product[15];
    int index;

    public boolean saveProduct(Product product){
        boolean isProductSaved = false;
        boolean isProductIdValid = false;
        boolean isProductNameValid = false;
        boolean isManufactureDateValid = false;
        boolean isCostValid = false;
        boolean isSellerValid = false;
        boolean isWarrantyYearsValid = false;
        boolean isOriginCountryValid = false;

        if(product.getProductId() > 0)
            isProductIdValid = true;

        if(product.getProductName() != null && !product.getProductName().isEmpty())
            isProductNameValid = true;

        if(product.getManufacturingDate() != null && !product.getManufacturingDate().isEmpty())
            isManufactureDateValid = true;

        if(product.getCost() > 0)
            isCostValid = true;

        if(product.getSeller() != null && !product.getSeller().isEmpty())
            isSellerValid = true;

        if(product.getWarrantyYears() > 0)
            isWarrantyYearsValid = true;

        if(product.getOriginCountry() != null && !product.getOriginCountry().isEmpty())
            isOriginCountryValid = true;

        if(isProductIdValid && isProductNameValid && isManufactureDateValid && isCostValid && isSellerValid && isWarrantyYearsValid && isOriginCountryValid){
            isProductSaved = true;
            this.product[index++] = product;
        }
        return isProductSaved;
    }

    public void getProductDetails(){
        for(Product prod:product){
            if(prod != null){
                System.out.println("______________________");
                System.out.println("Product Id : "+prod.getProductId());
                System.out.println("Product Name : "+prod.getProductName());
                System.out.println("Manufacturing Date : "+prod.getManufacturingDate());
                System.out.println("Product Cost : "+prod.getCost());
                System.out.println("Seller Name : "+prod.getSeller());
                System.out.println("Years of Warranty : "+prod.getWarrantyYears());
                System.out.println("Is Warranty expired? : "+prod.getHasWarrantyExpired());
                System.out.println("Country of Origin : "+prod.getOriginCountry());
            }
        }
    }

    public boolean updateManufactureDateById(int productId, String manufacturingDate){
        boolean isManufactureDateUpdated = false;
        for(Product prod:product){
            if(prod != null){
                if(productId == prod.getProductId()){
                    prod.setManufacturingDate(manufacturingDate);
                    System.out.println("Manufacturing date has been updated");
                    isManufactureDateUpdated = true;
                    return isManufactureDateUpdated;
                }
            }

        }
        System.out.println("Product could not be found with the ID : "+productId);
        return isManufactureDateUpdated;
    }

    public boolean updateCostBySeller(String seller, int cost){
        boolean isCostUpdated = false;
        for(Product prod:product){
            if(prod != null){
                if(seller == prod.getSeller()){
                    prod.setCost(cost);
                    System.out.println("Cost has been updated");
                    isCostUpdated = true;
                    return isCostUpdated;
                }
            }
        }
        System.out.println("Product could not be found with the Seller : "+seller);
        return isCostUpdated;
    }

    public boolean updateWarrantyYearsById(int productId, int warrantyYears){
        boolean isWarrantyUpdated = false;
        for(Product prod:product){
            if(prod != null){
                if(productId == prod.getProductId()){
                    prod.setWarrantyYears(warrantyYears);
                    System.out.println("Warranty Years has been updated");
                    isWarrantyUpdated = true;
                    return isWarrantyUpdated;
                }
            }
        }
        System.out.println("Product could not be found with the ID : "+productId);
        return isWarrantyUpdated;
    }

    public boolean updateWarrantyYearsByName(String productName, int warrantyYears){
        boolean isWarrantyUpdated = false;
        for(Product prod:product){
            if(prod != null){
                if(productName == prod.getProductName()){
                    prod.setWarrantyYears(warrantyYears);
                    System.out.println("Warranty Years has been updated");
                    isWarrantyUpdated = true;
                    return isWarrantyUpdated;
                }
            }
        }
        System.out.println("Product could not be found with the name : "+productName);
        return isWarrantyUpdated;
    }
}
