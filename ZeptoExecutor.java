class ZeptoExecutor{
	public static void main(String[] hungry){
		String food = "Kiwi";
		int price = Zepto.getPrice(food);
		
		System.out.println("The price for "+food+" is "+price);
	}
}