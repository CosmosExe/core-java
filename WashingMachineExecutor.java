class WashingMachineExecutor{
	public static void main(String[] air){
		int price = WashingMachine.getPrice();
		String brand = WashingMachine.getBrand();
		String model = WashingMachine.getModel();
		String itemType = WashingMachine.getItemType();
		String asin = WashingMachine.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Washing Machine is " + brand);
		System.out.println("The price of the Washing Machine is " + price);
		System.out.println("The model of the Washing Machine is " + model);
		System.out.println("The asin is " + asin);
	}
}