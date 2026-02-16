class TabletExecutor{
	public static void main(String[] air){
		int price = Tablet.getPrice();
		String brand = Tablet.getBrand();
		String model = Tablet.getModel();
		String itemType = Tablet.getItemType();
		String asin = Tablet.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Tablet is " + brand);
		System.out.println("The price of the Tablet is " + price);
		System.out.println("The model of the Tablet is " + model);
		System.out.println("The asin is " + asin);
	}
}