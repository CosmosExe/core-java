class AirFryerExecutor{
	public static void main(String[] air){
		int price = AirFryer.getPrice();
		String brand = AirFryer.getBrand();
		String model = AirFryer.getModel();
		String itemType = AirFryer.getItemType();
		String asin = AirFryer.getASIN();
		
		System.out.println("The type of item is :"+itemType);
		System.out.println("The brand of Air Fryer is "+brand);
		System.out.println("The price of the Air Fryer is "+price);
		System.out.println("The model of the Air Fryer is "+model);
		System.out.println("The asin is "+asin);
	}
}