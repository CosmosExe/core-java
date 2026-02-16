class DrillExecutor{
	public static void main(String[] air){
		int price = Drill.getPrice();
		String brand = Drill.getBrand();
		String model = Drill.getModel();
		String itemType = Drill.getItemType();
		String asin = Drill.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Drill is " + brand);
		System.out.println("The price of the Drill is " + price);
		System.out.println("The model of the Drill is " + model);
		System.out.println("The asin is " + asin);
	}
}