class RouterExecutor{
	public static void main(String[] air){
		int price = Router.getPrice();
		String brand = Router.getBrand();
		String model = Router.getModel();
		String itemType = Router.getItemType();
		String asin = Router.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Router is " + brand);
		System.out.println("The price of the Router is " + price);
		System.out.println("The model of the Router is " + model);
		System.out.println("The asin is " + asin);
	}
}