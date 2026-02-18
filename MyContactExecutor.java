class MyContactExecutor{
	public static void main(String[] numbers){
		String contact = "San";
		long contactNumber = MyContact.getContactNumber(contact);
		
		System.out.println("The contact number of "+contact+" is "+contactNumber);
	}
}
