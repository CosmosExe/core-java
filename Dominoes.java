class Dominoes{
	static int price;
	
	static int getPrice(String foodName){
		if(foodName == "Farmhouse"){
			price = 525;
			return price;
		}
		else if(foodName == "Peppy Paneer"){
			price = 525;
			return price;
		}
		else if(foodName == "Veggie Paradise"){
			price = 525;
			return price;
		}
		else if(foodName == "Indi Tandoori Paneer"){
			price = 625;
			return price;
		}
		else if(foodName == "Cheese N Corn"){
			price = 445;
			return price;
		}
		else if(foodName == "Margherita"){
			price = 295;
			return price;
		}
		else if(foodName == "Double Cheese Margherita"){
			price = 445;
			return price;
		}
		else if(foodName == "Fresh Veggie"){
			price = 445;
			return price;
		}
		else if(foodName == "Paneer Makhani"){
			price = 625;
			return price;
		}
		else if(foodName == "Chicken Dominator"){
			price = 685;
			return price;
		}
		else if(foodName == "Pepper Barbeque Chicken"){
			price = 515;
			return price;
		}
		else if(foodName == "Chicken Golden Delight"){
			price = 515;
			return price;
		}
		else if(foodName == "Indi Chicken Tikka"){
			price = 685;
			return price;
		}
		else if(foodName == "Non Veg Supreme"){
			price = 685;
			return price;
		}
		else if(foodName == "Chicken Fiesta"){
			price = 515;
			return price;
		}
		else if(foodName == "Spiced Double Chicken"){
			price = 685;
			return price;
		}
		else if(foodName == "Stuffed Garlic Bread"){
			price = 185;
			return price;
		}
		else if(foodName == "Classic Garlic Bread"){
			price = 135;
			return price;
		}
		else if(foodName == "Choco Lava Cake"){
			price = 125;
			return price;
		}
		else if(foodName == "Taco Mexicana"){
			price = 175;
			return price;
		}
		else if(foodName == "Taco Mexicana"){
			price = 195;
			return price;
		}
		else if(foodName == "Red Velvet Lava Cake"){
			price = 145;
			return price;
		}
		else if(foodName == "Butterscotch Mousse"){
			price = 125;
			return price;
		}
		else if(foodName == "2 Pizzas at ₹249 deal"){
			price = 498;
			return price;
		}
		else if(foodName == "2 Pizzas at ₹399 deal"){
			price = 798;
			return price;
		}
		else if(foodName == "Extravaganza"){
			price = 625;
			return price;
		}
		else if(foodName == "5 Pepper"){
			price = 525;
			return price;
		}
		else if(foodName == "Paneer Tikka"){
			price = 525;
			return price;
		}
		else if(foodName == "Onion Pizza Mania"){
			price = 85;
			return price;
		}
		else if(foodName == "Capsicum Pizza Mania"){
			price = 95;
			return price;
		}
		else if(foodName == "Golden Corn Mania"){
			price = 105;
			return price;
		}
		else if(foodName == "Paneer Onion Mania"){
			price = 135;
			return price;
		}
		else if(foodName == "Chicken Sausage Mania"){
			price = 125;
			return price;
		}
		else if(foodName == "Veg Zingy Parcel"){
			price = 75;
			return price;
		}
		else if(foodName == "Paneer Zingy Parcel"){
			price = 85;
			return price;
		}
		else if(foodName == "Chicken Zingy Parcel"){
			price = 95;
			return price;
		}
		else if(foodName == "Potato Cheese Shots"){
			price = 135;
			return price;
		}
		else if(foodName == "Cracker Pepper Wings"){
			price = 245;
			return price;
		}
		else if(foodName == "Roasted Chicken Wings"){
			price = 245;
			return price;
		}
		else if(foodName == "Meatballs"){
			price = 210;
			return price;
		}
		else if(foodName == "Burger Pizza"){
			price = 135;
			return price;
		}
		else if(foodName == "Burger Pizza"){
			price = 165;
			return price;
		}
		else if(foodName == "Burger Pizza"){
			price = 195;
			return price;
		}
		else if(foodName == "Cheesy Dip"){
			price = 40;
			return price;
		}
		else if(foodName == "Tomato Ketchup Sachet"){
			price = 3;
			return price;
		}
		else if(foodName == "7Up"){
			price = 75;
			return price;
		}
		else if(foodName == "Pepsi Black"){
			price = 55;
			return price;
		}
		else if(foodName == "Moroccan Pasta"){
			price = 195;
			return price;
		}
		else if(foodName == "Moroccan Pasta"){
			price = 215;
			return price;
		}
		else if(foodName == "Creamy Tomato Pasta"){
			price = 195;
			return price;
		}
		else if(foodName == "Chicken Meatballs"){
			price = 225;
			return price;
		}
		else if(foodName == "Veg Parcel"){
			price = 140;
			return price;
		}
		else if(foodName == "Paneer Parcel"){
			price = 160;
			return price;
		}
		else if(foodName == "Chicken Parcel"){
			price = 180;
			return price;
		}
		else if(foodName == "Garlic Bread & Dip Combo"){
			price = 170;
			return price;
		}
		else{
			price = 0;
			System.out.println("No food item found by this name");
		}
		return price;
	}
}