class MonitorExecutor{
	public static void main(String[] monitor){
		int price = Monitor.getPrice();
		String brand = Monitor.getBrand();
		String model = Monitor.getModel();
		String itemType = Monitor.getItemType();
		String asin = Monitor.getASIN();
		
		System.out.println("The type of product is "+itemType);
		System.out.println("The brand of the monitor is "+brand);
		System.out.println("The price of the monitor is "+price);
		System.out.println("The model of the monitor is "+model);
		System.out.println("The asin is "+asin);
	}
}