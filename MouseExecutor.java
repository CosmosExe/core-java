class MouseExecutor{
	public static void main(String[] razer){
		int price = Mouse.getPrice();
		String brand = Mouse.getBrand();
		String model = Mouse.getModel();
		String itemType = Mouse.getItemType();
		String asin = Mouse.getASIN();
		
		System.out.println("The type of product is "+itemType);
		System.out.println("The brand of the gaming mouse is "+brand);
		System.out.println("The price of the gaming mouse is "+price);
		System.out.println("The model of the gaming mouse is "+model);
		System.out.println("The asin is "+asin);
	}
}