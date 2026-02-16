class HairDryerExecutor{
	public static void main(String[] air){
		int price = HairDryer.getPrice();
		String brand = HairDryer.getBrand();
		String model = HairDryer.getModel();
		String itemType = HairDryer.getItemType();
		String asin = HairDryer.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Hair Dryer is " + brand);
		System.out.println("The price of the Hair Dryer is " + price);
		System.out.println("The model of the Hair Dryer is " + model);
		System.out.println("The asin is " + asin);
	}
}