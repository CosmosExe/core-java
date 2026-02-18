class KFCExecutor{
	public static void main(String[] hungry){
		String food = "Classic Zinger Burger";
		int price = KFC.getPrice(food);
		
		System.out.println("The price for "+food+" is "+price);
	}
}