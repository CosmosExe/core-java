class NerfExecutor{
	public static void main(String[] fortnite){
		int price = Nerf.getPrice();
		String brand = Nerf.getBrand();
		String model = Nerf.getModel();
		String itemType = Nerf.getItemType();
		String asin = Nerf.getASIN();
		
		System.out.println("The type of product is "+itemType);
		System.out.println("The brand of the product is "+brand);
		System.out.println("The price of the Nerf gun is "+price);
		System.out.println("The model of the Nerf gun is "+model);
		System.out.println("The asin is "+asin);
	}
}