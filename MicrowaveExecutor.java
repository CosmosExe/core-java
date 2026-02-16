class MicrowaveExecutor{
	public static void main(String[] air){
		int price = Microwave.getPrice();
		String brand = Microwave.getBrand();
		String model = Microwave.getModel();
		String itemType = Microwave.getItemType();
		String asin = Microwave.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Microwave is " + brand);
		System.out.println("The price of the Microwave is " + price);
		System.out.println("The model of the Microwave is " + model);
		System.out.println("The asin is " + asin);
	}
}