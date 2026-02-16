class CameraExecutor{
	public static void main(String[] air){
		int price = Camera.getPrice();
		String brand = Camera.getBrand();
		String model = Camera.getModel();
		String itemType = Camera.getItemType();
		String asin = Camera.getASIN();
		
		System.out.println("The type of item is :" + itemType);
		System.out.println("The brand of the Camera is " + brand);
		System.out.println("The price of the Camera is " + price);
		System.out.println("The model of the Camera is " + model);
		System.out.println("The asin is " + asin);
	}
}