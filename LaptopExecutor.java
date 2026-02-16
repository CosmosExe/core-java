class LaptopExecutor {
    public static void main(String[] args) {
        int price = Laptop.getPrice();
        String brand = Laptop.getBrand();
        String model = Laptop.getModel();
        String itemType = Laptop.getItemType();
        String asin = Laptop.getASIN();

        System.out.println("The type of item is :" + itemType);
        System.out.println("The brand of the Laptop is " + brand);
        System.out.println("The price of the Laptop is " + price);
        System.out.println("The model of the Laptop is " + model);
        System.out.println("The asin is " + asin);
    }
}