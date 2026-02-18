class Zomato{
	static int price;
	
	static int getPrice(String foodName){
		if(foodName == "Lucknowi Mutton Biryani"){
			price = 445;
			return price;
		}
		else if(foodName == "Rava Masala Dosa"){
			price = 140;
			return price;
		}
		else if(foodName == "Chicken Keema Pav"){
			price = 265;
			return price;
		}
		else if(foodName == "Spring Rolls"){
			price = 185;
			return price;
		}
		else if(foodName == "Chicken Steamed Momos"){
			price = 175;
			return price;
		}
		else if(foodName == "Paneer Fried Momos"){
			price = 195;
			return price;
		}
		else if(foodName == "North Indian Thali"){
			price = 310;
			return price;
		}
		else if(foodName == "Chicken Tikka Burger"){
			price = 210;
			return price;
		}
		else if(foodName == "Aloo Tikki Burger"){
			price = 105;
			return price;
		}
		else if(foodName == "French Fries"){
			price = 160;
			return price;
		}
		else if(foodName == "Oreo Milkshake"){
			price = 215;
			return price;
		}
		else if(foodName == "Virgin Mojito"){
			price = 175;
			return price;
		}
		else if(foodName == "Brownie with Ice Cream"){
			price = 235;
			return price;
		}
		else if(foodName == "Death by Chocolate"){
			price = 280;
			return price;
		}
		else if(foodName == "Laccha Paratha"){
			price = 75;
			return price;
		}
		else if(foodName == "Rumali Roti"){
			price = 50;
			return price;
		}
		else if(foodName == "Garlic Mushroom"){
			price = 255;
			return price;
		}
		else if(foodName == "Tandoori Veg Platter"){
			price = 485;
			return price;
		}
		else if(foodName == "Chicekn Afghani Tikka"){
			price = 395;
			return price;
		}
		else if(foodName == "Methi Matar Malai"){
			price = 330;
			return price;
		}
		else if(foodName == "Shahi Paneer"){
			price = 350;
			return price;
		}
		else if(foodName == "Chicken Kalmi Kebab"){
			price = 360;
			return price;
		}
		else if(foodName == "Fish Curry"){
			price = 475;
			return price;
		}
		else if(foodName == "Paneer Pasanda"){
			price = 365;
			return price;
		}
		else if(foodName == "Veg Jalfrezi"){
			price = 265;
			return price;
		}
		else if(foodName == "Fruit Salad"){
			price = 160;
			return price;
		}
		else if(foodName == "Cold Coffee with Ice Cream"){
			price = 195;
			return price;
		}
		else if(foodName == "Masala Chai"){
			price = 150;
			return price;
		}
		else if(foodName == "Veg Lasagna"){
			price = 365;
			return price;
		}
		else if(foodName == "Peri Peri Chicken Wings"){
			price = 285;
			return price;
		}
		else if(foodName == "Tandoori Fish Tikka"){
			price = 510;
			return price;
		}
		else if(foodName == "Misal Pav"){
			price = 125;
			return price;
		}
		else if(foodName == "Dahi Puri"){
			price = 95;
			return price;
		}
		else if(foodName == "Sev Puri"){
			price = 85;
			return price;
		}
		else if(foodName == "Papdi Chaat"){
			price = 110;
			return price;
		}
		else if(foodName == "Samosa Chole Chaat"){
			price = 125;
			return price;
		}
		else if(foodName == "Mutton Bhuna Gosht"){
			price = 580;
			return price;
		}
		else if(foodName == "Chicken Handi"){
			price = 495;
			return price;
		}
		else if(foodName == "Vanilla Milkshake"){
			price = 170;
			return price;
		}
		else if(foodName == "Hot Chocolate Fudge"){
			price = 210;
			return price;
		}
		else if(foodName == "Kulfi Falooda"){
			price = 185;
			return price;
		}
		else if(foodName == "Chicken Manchurian"){
			price = 310;
			return price;
		}
		else if(foodName == "American Chopsuey"){
			price = 295;
			return price;
		}
		else if(foodName == "Prawns Koliwada"){
			price = 540;
			return price;
		}
		else if(foodName == "Chicken Reshmi Kebab"){
			price = 375;
			return price;
		}
		else if(foodName == "Veg Seekh Kebab"){
			price = 280;
			return price;
		}
		else if(foodName == "Mushroom Tikka"){
			price = 295;
			return price;
		}
		else if(foodName == "Egg Fried Rice"){
			price = 220;
			return price;
		}
		else if(foodName == "Chilli Chicken"){
			price = 310;
			return price;
		}
		else if(foodName == "Veg Spring Roll"){
			price = 150;
			return price;
		}
		else if(foodName == "Chicken Lollipop"){
			price = 325;
			return price;
		}
		else if(foodName == "Moong Dal Halwa"){
			price = 135;
			return price;
		}
		else if(foodName == "Rabri"){
			price = 120;
			return price;
		}
		else if(foodName == "Lemon Iced Tea"){
			price = 110;
			return price;
		}
		else{
			price = 0;
			System.out.println("No food item found by this name");
		}
		return price;
	}
}