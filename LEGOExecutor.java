class LEGOExecutor{
	public static void main(String[] technic){
		int price = LEGO.getPrice();
		String brand = LEGO.getBrand();
		String model = LEGO.getModel();
		String itemType = LEGO.getItemType();
		String asin = LEGO.getASIN();
		
		System.out.println("The type of item is "+itemType);
		System.out.println("The brand of building blocks is "+brand);
		System.out.println("The price of the LEGO is "+price);
		System.out.println("The model of the LEGO is "+model);
		System.out.println("The asin is "+asin);
	}
}