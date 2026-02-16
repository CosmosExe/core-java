class ElectricKettleExecutor{
	public static void main(String[] air){
		int price = ElectricKettle.getPrice();
		String brand = ElectricKettle.getBrand();
		String model = ElectricKettle.getModel();
		String itemType = ElectricKettle.getItemType();
		String asin = ElectricKettle.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Electric Kettle is " + brand);
		System.out.println("The price of the Electric Kettle is " + price);
		System.out.println("The model of the Electric Kettle is " + model);
		System.out.println("The asin is " + asin);
	}
}