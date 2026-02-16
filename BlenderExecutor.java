class BlenderExecutor{
	public static void main(String[] air){
		int price = Blender.getPrice();
		String brand = Blender.getBrand();
		String model = Blender.getModel();
		String itemType = Blender.getItemType();
		String asin = Blender.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Blender is " + brand);
		System.out.println("The price of the Blender is " + price);
		System.out.println("The model of the Blender is " + model);
		System.out.println("The asin is " + asin);
	}
}