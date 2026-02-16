class EarBudsExecutor{
	public static void main(String[] samsung){
		int price = EarBuds.getPrice();
		String brand = EarBuds.getBrand();
		String itemType = EarBuds.getItemType();
		String model = EarBuds.getModel();
		String asin = EarBuds.getASIN();
		
		System.out.println("The type of item is "+itemType);
		System.out.println("The ear buds brand is "+brand);
		System.out.println("The brand of the ear buds is "+price);
		System.out.println("The model of the ear buds is "+model);
		System.out.println("The asin is "+asin);
	}
}