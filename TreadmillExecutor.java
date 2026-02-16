class TreadmillExecutor{
	public static void main(String[] air){
		int price = Treadmill.getPrice();
		String brand = Treadmill.getBrand();
		String model = Treadmill.getModel();
		String itemType = Treadmill.getItemType();
		String asin = Treadmill.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Treadmill is " + brand);
		System.out.println("The price of the Treadmill is " + price);
		System.out.println("The model of the Treadmill is " + model);
		System.out.println("The asin is " + asin);
	}
}