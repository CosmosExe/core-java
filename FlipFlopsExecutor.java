class FlipFlopsExecutor{
	public static void main(String[] sparx){
		int price = FlipFlops.getPrice();
		String brand = FlipFlops.getBrand();
		String itemType = FlipFlops.getItemType();
		String model = FlipFlops.getModel();
		String asin = FlipFlops.getASIN();
		
		System.out.println("The type of item is "+itemType);
		System.out.println("The Flip flop brand is "+brand);
		System.out.println("The brand of the Flip flop is "+price);
		System.out.println("The model of the Flip flop is "+model);
		System.out.println("The asin is "+asin);
	}
}