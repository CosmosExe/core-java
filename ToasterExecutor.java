class ToasterExecutor{
	public static void main(String[] air){
		int price = Toaster.getPrice();
		String brand = Toaster.getBrand();
		String model = Toaster.getModel();
		String itemType = Toaster.getItemType();
		String asin = Toaster.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Toaster is " + brand);
		System.out.println("The price of the Toaster is " + price);
		System.out.println("The model of the Toaster is " + model);
		System.out.println("The asin is " + asin);
	}
}