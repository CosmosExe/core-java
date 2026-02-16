class PowerBankExecutor{
	public static void main(String[] air){
		int price = PowerBank.getPrice();
		String brand = PowerBank.getBrand();
		String model = PowerBank.getModel();
		String itemType = PowerBank.getItemType();
		String asin = PowerBank.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Power Bank is " + brand);
		System.out.println("The price of the Power Bank is " + price);
		System.out.println("The model of the Power Bank is " + model);
		System.out.println("The asin is " + asin);
	}
}