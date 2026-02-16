class HeadphoneExecutor{
	public static void main(String[] sony){
		int price = Headphone.getPrice();
		String brand = Headphone.getBrand();
		String modelNumber = Headphone.getModelNumber();
		String modelName = Headphone.getModelName();
		String asin = Headphone.getASIN();
		
		System.out.println("The headphone brand is "+brand);
		System.out.println("The price of the headphone is "+price);
		System.out.println("The model number of the headphone is "+modelNumber);
		System.out.println("The model name of the headphone is "+modelName);
		System.out.println("The asin is "+asin);
	}
}