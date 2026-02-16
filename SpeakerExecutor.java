class SpeakerExecutor{
	public static void main(String[] air){
		int price = Speaker.getPrice();
		String brand = Speaker.getBrand();
		String model = Speaker.getModel();
		String itemType = Speaker.getItemType();
		String asin = Speaker.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Speaker is " + brand);
		System.out.println("The price of the Speaker is " + price);
		System.out.println("The model of the Speaker is " + model);
		System.out.println("The asin is " + asin);
	}
}