class EatSureExecutor{
	public static void main(String[] hungry){
		String food = "Lunchbox Dal Chawal";
		int price = EatSure.getPrice(food);
		
		System.out.println("The price for "+food+" is "+price);
	}
}