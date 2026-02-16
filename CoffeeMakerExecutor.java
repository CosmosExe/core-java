class CoffeeMakerExecutor{
	public static void main(String[] air){
		int price = CoffeeMaker.getPrice();
		String brand = CoffeeMaker.getBrand();
		String model = CoffeeMaker.getModel();
		String itemType = CoffeeMaker.getItemType();
		String asin = CoffeeMaker.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Coffee Maker is " + brand);
		System.out.println("The price of the Coffee Maker is " + price);
		System.out.println("The model of the Coffee Maker is " + model);
		System.out.println("The asin is " + asin);
	}
}