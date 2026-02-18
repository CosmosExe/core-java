class SwiggyExecutor{
	public static void main(String[] hungry){
		String food = "Dal Tadka";
		int price = Swiggy.getPrice(food);
		
		System.out.println("The price for "+food+" is "+price);
	}
}