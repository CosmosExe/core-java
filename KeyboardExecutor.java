class KeyboardExecutor{
	public static void main(String[] air){
		int price = Keyboard.getPrice();
		String brand = Keyboard.getBrand();
		String model = Keyboard.getModel();
		String itemType = Keyboard.getItemType();
		String asin = Keyboard.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Keyboard is " + brand);
		System.out.println("The price of the Keyboard is " + price);
		System.out.println("The model of the Keyboard is " + model);
		System.out.println("The asin is " + asin);
	}
}