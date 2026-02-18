class KFC{
	static int price;
	
	static int getPrice(String foodName){
		if(foodName == "8pc Hot & Crispy Bucket"){
			price = 720;
			return price;
		}
		else if(foodName == "12pc Strips Bucket"){
			price = 650;
			return price;
		}
		else if(foodName == "Chicken Popcorn"){
			price = 265;
			return price;
		}
		else if(foodName == "Classic Zinger Burger"){
			price = 210;
			return price;
		}
		else if(foodName == "Veg Zinger Burger"){
			price = 195;
			return price;
		}
		else if(foodName == "Tandoori Zinger"){
			price = 235;
			return price;
		}
		else if(foodName == "Chicken Longer Burger"){
			price = 135;
			return price;
		}
		else if(foodName == "Mingles Bucket"){
			price = 385;
			return price;
		}
		else if(foodName == "4pc Hot Wings"){
			price = 185;
			return price;
		}
		else if(foodName == "Rice Bowl"){
			price = 225;
			return price;
		}
		else if(foodName == "Veg Rice Bowl"){
			price = 195;
			return price;
		}
		else if(foodName == "Smoky Grilled"){
			price = 285;
			return price;
		}
		else if(foodName == "Chicken Roll"){
			price = 145;
			return price;
		}
		else if(foodName == "Veg Roll"){
			price = 125;
			return price;
		}
		else if(foodName == "Medium Fries"){
			price = 115;
			return price;
		}
		else if(foodName == "Peri Peri Fries"){
			price = 135;
			return price;
		}
		else if(foodName == "Chocolate Mud Pie"){
			price = 145;
			return price;
		}
		else if(foodName == "Coffee Mousse Cake"){
			price = 145;
			return price;
		}
		else if(foodName == "Pepsi PET"){
			price = 75;
			return price;
		}
		else if(foodName == "Mirinda"){
			price = 75;
			return price;
		}
		else if(foodName == "7Up"){
			price = 75;
			return price;
		}
		else if(foodName == "Tandoori Masala Dip"){
			price = 35;
			return price;
		}
		else if(foodName == "Dynamite Mayo Dip"){
			price = 35;
			return price;
		}
		else if(foodName == "Chicken Krisper Burger"){
			price = 145;
			return price;
		}
		else if(foodName == "Veg Krisper Burger"){
			price = 135;
			return price;
		}
		else if(foodName == "Stay Home Bucket"){
			price = 850;
			return price;
		}
		else if(foodName == "Ultimate Savings Bucket"){
			price = 785;
			return price;
		}
		else if(foodName == "All-in-One Box"){
			price = 225;
			return price;
		}
		else if(foodName == "Hot & Crispy"){
			price = 265;
			return price;
		}
		else if(foodName == "Double Chicken Roll"){
			price = 210;
			return price;
		}
		else if(foodName == "Spiced Chicken Strips"){
			price = 195;
			return price;
		}
		else if(foodName == "KFC Corn Salad"){
			price = 115;
			return price;
		}
		else if(foodName == "Iced Tea"){
			price = 110;
			return price;
		}
		else if(foodName == "Boneless Strips"){
			price = 185;
			return price;
		}
		else if(foodName == "Smoky Red Grilled"){
			price = 495;
			return price;
		}
		else if(foodName == "Big 8 Bucket"){
			price = 755;
			return price;
		}
		else if(foodName == "Tandoori Gravy"){
			price = 55;
			return price;
		}
		else if(foodName == "Mineral Water"){
			price = 40;
			return price;
		}
		else if(foodName == "Nashville Dip"){
			price = 35;
			return price;
		}
		else if(foodName == "Popcorn Rice Box"){
			price = 245;
			return price;
		}
		else if(foodName == "Buddy Meal"){
			price = 555;
			return price;
		}
		else if(foodName == "2pc Smoky Red"){
			price = 275;
			return price;
		}
		else if(foodName == "4pc Hot Wings"){
			price = 195;
			return price;
		}
		else if(foodName == "Large Popcorn"){
			price = 265;
			return price;
		}
		else if(foodName == "Regular Popcorn"){
			price = 135;
			return price;
		}
		else if(foodName == "Large Fries"){
			price = 145;
			return price;
		}
		else if(foodName == "6pc Boneless Strips"){
			price = 295;
			return price;
		}
		else if(foodName == "1pc Smoky Red"){
			price = 145;
			return price;
		}
		else if(foodName == "Dynamite Spicy Mayo"){
			price = 40;
			return price;
		}
		else if(foodName == "Pack of 4 Dips"){
			price = 125;
			return price;
		}
		else if(foodName == "Chicken & Fries Bucket"){
			price = 345;
			return price;
		}
		else if(foodName == "Popcorn & Fries Bucket"){
			price = 365;
			return price;
		}
		else if(foodName == "4pc Hot & Crispy"){
			price = 485;
			return price;
		}
		else if(foodName == "2pc Hot & Crispy"){
			price = 265;
			return price;
		}
		else if(foodName == "5pc Leg Piece Bucket"){
			price = 495;
			return price;
		}
		else{
			price = 0;
			System.out.println("No food item found by this name");
		}
		return price;
	}
}