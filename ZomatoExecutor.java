class ZomatoExecutor{
	public static void main(String[] hungry){
		String food = "French Fries";
		int price = Zomato.getPrice(food);
		
		System.out.println("The price for "+food+" is "+price);
	}
}