class ProjectorExecutor{
	public static void main(String[] air){
		int price = Projector.getPrice();
		String brand = Projector.getBrand();
		String model = Projector.getModel();
		String itemType = Projector.getItemType();
		String asin = Projector.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Projector is " + brand);
		System.out.println("The price of the Projector is " + price);
		System.out.println("The model of the Projector is " + model);
		System.out.println("The asin is " + asin);
	}
}