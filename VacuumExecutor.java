class VacuumExecutor{
	public static void main(String[] air){
		int price = Vacuum.getPrice();
		String brand = Vacuum.getBrand();
		String model = Vacuum.getModel();
		String itemType = Vacuum.getItemType();
		String asin = Vacuum.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Vacuum is " + brand);
		System.out.println("The price of the Vacuum is " + price);
		System.out.println("The model of the Vacuum is " + model);
		System.out.println("The asin is " + asin);
	}
}