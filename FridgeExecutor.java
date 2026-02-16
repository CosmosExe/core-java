class FridgeExecutor{
	public static void main(String[] samsung){
		int price = Fridge.getPrice();
		String brand = Fridge.getBrand();
		String model = Fridge.getModel();
		String asin = Fridge.getASIN();
		String itemType = Fridge.getItemType();
		
		System.out.println("The type of item is "+itemType);
		System.out.println("The refrigerator brand is "+brand);
		System.out.println("The model of the refrigerator is "+model);
		System.out.println("The price of the refrigerator is "+price);
		System.out.println("The asin is "+asin);
	}
}