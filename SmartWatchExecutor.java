class SmartWatchExecutor{
	public static void main(String[] garmin){
		String brand = SmartWatch.getBrand();
		int price = SmartWatch.getPrice();
		String model = SmartWatch.getModel();
		String asin = SmartWatch.getASIN();
		
		System.out.println("The watch brand is "+brand);
		System.out.println("The price of the watch is "+price);
		System.out.println(model+" is the model number for the watch");
		System.out.println(asin+" is the ASIN number");
	}
}