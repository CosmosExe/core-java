class BlinkitExecutor{
	public static void main(String[] hungry){
		String food = "Monster Energy Drink";
		int price = Blinkit.getPrice(food);
		
		System.out.println("The price for "+food+" is "+price);
	}
}