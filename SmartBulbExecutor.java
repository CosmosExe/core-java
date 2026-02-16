class SmartBulbExecutor{
	public static void main(String[] air){
		int price = SmartBulb.getPrice();
		String brand = SmartBulb.getBrand();
		String model = SmartBulb.getModel();
		String itemType = SmartBulb.getItemType();
		String asin = SmartBulb.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Smart Bulb is " + brand);
		System.out.println("The price of the Smart Bulb is " + price);
		System.out.println("The model of the Smart Bulb is " + model);
		System.out.println("The asin is " + asin);
	}
}