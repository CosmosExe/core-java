package com.xworkz.amazonapp;

import com.sun.source.tree.WhileLoopTree;
import com.xworkz.amazonapp.amazon.Amazon;
import com.xworkz.amazonapp.products.Product;

public class AmazonAppExecutor {
    public static void main(String[] args) {
        Amazon amazon = new Amazon();

        Product phone = new Product();

        phone.setProductId(10);
        phone.setProductName("Samsung S23 Ultra");
        phone.setManufacturingDate("02-02-23");
        phone.setCost(73000);
        phone.setSeller("Samsung");
        phone.setWarrantyYears(1);
        phone.setHasWarrantyExpired(true);
        phone.setOriginCountry("South Korea");

        Product console = new Product();

        console.setProductId(11);
        console.setProductName("PlayStation 5 Pro");
        console.setManufacturingDate("10-11-23");
        console.setCost(45000);
        console.setSeller("Sony");
        console.setWarrantyYears(1);
        console.setHasWarrantyExpired(false);
        console.setOriginCountry("Japan");

        Product shoes = new Product();

        shoes.setProductId(12);
        shoes.setProductName("Nike Air Jordan 1");
        shoes.setManufacturingDate("15-05-23");
        shoes.setCost(12000);
        shoes.setSeller("Nike Official");
        shoes.setWarrantyYears(2);
        shoes.setHasWarrantyExpired(true);
        shoes.setOriginCountry("Vietnam");

        Product watch = new Product();

        watch.setProductId(13);
        watch.setProductName("Samsung Galaxy Watch 6");
        watch.setManufacturingDate("26-07-23");
        watch.setCost(30000);
        watch.setSeller("SamsungUSA");
        watch.setWarrantyYears(1);
        watch.setHasWarrantyExpired(false);
        watch.setOriginCountry("USA");

        Product buds = new Product();

        buds.setProductId(14);
        buds.setProductName("Samsung Galaxy Buds2 Pro");
        buds.setManufacturingDate("10-08-23");
        buds.setCost(15000);
        buds.setSeller("SamsungVietnam");
        buds.setWarrantyYears(1);
        buds.setHasWarrantyExpired(false);
        buds.setOriginCountry("Vietnam");

        Product vr = new Product();

        vr.setProductId(15);
        vr.setProductName("Meta Quest 3");
        vr.setManufacturingDate("10-10-23");
        vr.setCost(50000);
        vr.setSeller("Meta");
        vr.setWarrantyYears(1);
        vr.setHasWarrantyExpired(false);
        vr.setOriginCountry("USA");

        Product wheel = new Product();

        wheel.setProductId(16);
        wheel.setProductName("Logitech G923");
        wheel.setManufacturingDate("20-01-23");
        wheel.setCost(35000);
        wheel.setSeller("Logitech");
        wheel.setWarrantyYears(2);
        wheel.setHasWarrantyExpired(false);
        wheel.setOriginCountry("China");

        Product tv = new Product();

        tv.setProductId(17);
        tv.setProductName("Samsung Neo QLED 4K");
        tv.setManufacturingDate("12-03-23");
        tv.setCost(120000);
        tv.setSeller("SamsungIndia");
        tv.setWarrantyYears(3);
        tv.setHasWarrantyExpired(false);
        tv.setOriginCountry("India");

        Product switch2 = new Product();

        switch2.setProductId(18);
        switch2.setProductName("Nintendo Switch 2");
        switch2.setManufacturingDate("01-03-24");
        switch2.setCost(40000);
        switch2.setSeller("Nintendo");
        switch2.setWarrantyYears(1);
        switch2.setHasWarrantyExpired(false);
        switch2.setOriginCountry("Japan");

        Product laptop = new Product();

        laptop.setProductId(19);
        laptop.setProductName("Asus ROG Zephyrus G14");
        laptop.setManufacturingDate("15-06-23");
        laptop.setCost(145000);
        laptop.setSeller("Asus");
        laptop.setWarrantyYears(2);
        laptop.setHasWarrantyExpired(false);
        laptop.setOriginCountry("Taiwan");

        amazon.saveProduct(phone);
        amazon.saveProduct(console);
        amazon.saveProduct(shoes);
        amazon.saveProduct(watch);
        amazon.saveProduct(buds);
        amazon.saveProduct(vr);
        amazon.saveProduct(wheel);
        amazon.saveProduct(tv);
        amazon.saveProduct(switch2);
        amazon.saveProduct(laptop);

        amazon.getProductDetails();

        amazon.updateManufactureDateById(10, "20-12-24");
        amazon.updateManufactureDateById(100, "30-12-30");

        amazon.updateCostBySeller("SamsungIndia", 150000);
        amazon.updateCostBySeller("Vivo", 101011);

        amazon.updateWarrantyYearsById(16, 5);
        amazon.updateWarrantyYearsById(100, 10);

        amazon.updateWarrantyYearsByName("Nintendo Switch 2", 5);
        amazon.updateWarrantyYearsByName("Razer Gaming Mouse", 10);

        amazon.getProductDetails();



    }
}
