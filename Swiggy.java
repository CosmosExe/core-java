class Swiggy{
	static int price;
	
	static int getPrice(String foodName){
		if(foodName == "Paneer Tikka Masala"){
			price = 345;
			return price;
		}
		else if(foodName =="Mutton Dum Biryani"){
			price = 480;
			return price;
		}
		else if(foodName == "Ghee Roast Masala Dosa"){
			price = 145;
			return price;
		}
		else if(foodName == "Veg Hakka Noodles"){
			price = 195;
			return price;
		}
		else if(foodName == "Butter Chicken"){
			price = 440;
			return price;
		}
		else if(foodName == "Dal Makhani"){
			price = 275;
			return price;
		}
		else if(foodName == "Butter Garlic Naan"){
			price = 65;
			return price;
		}
		else if(foodName == "Chicken Lollypop"){
			price = 295;
			return price;
		}
		else if(foodName == "Idli Sambar"){
			price = 75;
			return price;
		}
		else if(foodName == "Tandoori Roti"){
			price = 28;
			return price;
		}
		else if(foodName == "Egg Curry"){
			price = 210;
			return price;
		}
		else if(foodName == "Chicken Fried Rice"){
			price = 240;
			return price;
		}
		else if(foodName == "Mixed Veg Paratha"){
			price = 95;
			return price;
		}
		else if(foodName == "Cold Coffee"){
			price = 160;
			return price;
		}
		else if(foodName == "Fresh Lime Soda"){
			price = 65;
			return price;
		}
		else if(foodName == "Gajar Ka Halwa"){
			price = 145;
			return price;
		}
		else if(foodName == "Gulab Jamun"){
			price = 85;
			return price;
		}
		else if(foodName == "Chicken Tikka"){
			price = 360;
			return price;
		}
		else if(foodName == "Mutton Rogan Josh"){
			price = 599;
			return price;
		}
		else if(foodName == "Palak Paneer"){
			price = 310;
			return price;
		}
		else if(foodName == "Chole Bhature"){
			price = 185;
			return price;
		}
		else if(foodName == "Pav Bhaji"){
			price = 160;
			return price;
		}
		else if(foodName == "Vada Pav"){
			price = 70;
			return price;
		}
		else if(foodName == "Honey Chilli Potato"){
			price = 220;
			return price;
		}
		else if(foodName == "Veg Biryani"){
			price = 260;
			return price;
		}
		else if(foodName == "Egg Biryani"){
			price = 285;
			return price;
		}
		else if(foodName == "Baingan Bharta"){
			price = 195;
			return price;
		}
		else if(foodName == "Bhindi Do Pyaza"){
			price = 225;
			return price;
		}
		else if(foodName == "Paneer Bhurji"){
			price = 260;
			return price;
		}
		else if(foodName == "Chicken Do Pyaza"){
			price = 390;
			return price;
		}
		else if(foodName == "Malai Kofta"){
			price = 315;
			return price;
		}
		else if(foodName == "Jeera Rice"){
			price = 160;
			return price;
		}
		else if(foodName == "Fish Tikka"){
			price = 499;
			return price;
		}
		else if(foodName == "Prawns Fry"){
			price = 550;
			return price;
		}
		else if(foodName == "Veg Pulao"){
			price = 185;
			return price;
		}
		else if(foodName == "Mutton Seekh Kebab"){
			price = 420;
			return price;
		}
		else if(foodName == "Paneer 65"){
			price = 245;
			return price;
		}
		else if(foodName == "Chicken 65"){
			price = 295;
			return price;
		}
		else if(foodName == "Gobi Manchurian"){
			price = 180;
			return price;
		}
		else if(foodName == "Sweet Corn Soup"){
			price = 125;
			return price;
		}
		else if(foodName == "Manchow Soup"){
			price = 135;
			return price;
		}
		else if(foodName == "Lemon Coriander Soup"){
			price = 130;
			return price;
		}
		else if(foodName == "Mushroom Masala"){
			price = 280;
			return price;
		}
		else if(foodName == "Aloo Gobi"){
			price = 210;
			return price;
		}
		else if(foodName == "Buttermilk"){
			price = 45;
			return price;
		}
		else if(foodName == "Lassi"){
			price = 90;
			return price;
		}
		else if(foodName == "Rasmalai"){
			price = 110;
			return price;
		}
		else if(foodName == "Chicken Shawarma Roll"){
			price = 165;
			return price;
		}
		else if(foodName == "Veg Grilled Sandwich"){
			price = 135;
			return price;
		}
		else if(foodName == "Chicken Club Sandwich"){
			price = 225;
			return price;
		}
		else if(foodName == "Crispy Corn"){
			price = 195;
			return price;
		}
		else if(foodName == "Schezwan Fried Rice"){
			price = 255;
			return price;
		}
		else if(foodName == "Tandoori Chicken"){
			price = 340;
			return price;
		}
		else if(foodName == "Kadhai Paneer"){
			price = 325;
			return price;
		}
		else if(foodName == "Dal Tadka"){
			price = 210;
			return price;
		}
		else{
			price = 0;
			System.out.println("No food item found by this name");
		}
		return price;
	}
}