class EatSure{
	static int price;
	
	static int getPrice(String foodName){
		if(foodName == "Behrouz Dum Gosht Biryani"){
			price = 565;
			return price;
		}
		else if(foodName == "Faasos Chicken Melt Wrap"){
			price = 245;
			return price;
		}
		else if(foodName == "Oven Story Maharaja Veg"){
			price = 525;
			return price;
		}
		else if(foodName == "Lunchbox Sabudana Khichdi"){
			price = 180;
			return price;
		}
		else if(foodName == "Good Bowl Paneer Tikka"){
			price = 255;
			return price;
		}
		else if(foodName == "Wendy's Spicy Aloo Crunch"){
			price = 115;
			return price;
		}
		else if(foodName == "Sweet Truth Red Velvet"){
			price = 160;
			return price;
		}
		else if(foodName == "Firangi Bake Mac n Cheese"){
			price = 265;
			return price;
		}
		else if(foodName == "SLAY Hazelnut Latte"){
			price = 235;
			return price;
		}
		else if(foodName == "Behrouz Zaikedaar Paneer"){
			price = 425;
			return price;
		}
		else if(foodName == "Faasos Signature Egg Wrap"){
			price = 199;
			return price;
		}
		else if(foodName == "Oven Story Smoked Chicken"){
			price = 560;
			return price;
		}
		else if(foodName == "Lunchbox Dal Chawal"){
			price = 199;
			return price;
		}
		else if(foodName == "Good Bowl Rajma Rice"){
			price = 215;
			return price;
		}
		else if(foodName == "Wendy's Homestyle Chicken"){
			price = 225;
			return price;
		}
		else if(foodName == "Sweet Truth Choco Decadence"){
			price = 185;
			return price;
		}
		else if(foodName == "Firangi Roast Chicken Lasagna"){
			price = 345;
			return price;
		}
		else if(foodName == "SLAY Vanilla Cold Brew"){
			price = 205;
			return price;
		}
		else if(foodName == "Behrouz Murgh Koobideh"){
			price = 385;
			return price;
		}
		else if(foodName == "Faasos Cheesy Corn Wrap"){
			price = 215;
			return price;
		}
		else if(foodName == "Oven Story Middle East Pizza"){
			price = 515;
			return price;
		}
		else if(foodName == "Lunchbox Methi Thepla (3pc)"){
			price = 135;
			return price;
		}
		else if(foodName == "Good Bowl Chicken Keema"){
			price = 285;
			return price;
		}
		else if(foodName == "Wendy's Chimichurri Chicken"){
			price = 245;
			return price;
		}
		else if(foodName == "Sweet Truth Cheesecake"){
			price = 210;
			return price;
		}
		else if(foodName == "Firangi Cheese Quesadilla"){
			price = 235;
			return price;
		}
		else if(foodName == "SLAY Iced Americano"){
			price = 175;
			return price;
		}
		else if(foodName == "Behrouz Falafel e Khaas"){
			price = 265;
			return price;
		}
		else if(foodName == "SLAY Madras Mud Mix"){
			price = 195;
			return price;
		}
		else if(foodName == "Behrouz Gosht Keema Biryani"){
			price = 595;
			return price;
		}
		else if(foodName == "Faasos Jumbo Chicken Wrap"){
			price = 320;
			return price;
		}
		else if(foodName == "Oven Story Garlic Bread"){
			price = 165;
			return price;
		}
		else if(foodName == "Lunchbox Curd Rice"){
			price = 175;
			return price;
		}
		else if(foodName == "Good Bowl Veg Meatball"){
			price = 265;
			return price;
		}
		else if(foodName == "Wendy's Ghost Chili Fries"){
			price = 135;
			return price;
		}
		else if(foodName == "Sweet Truth Pancakes"){
			price = 235;
			return price;
		}
		else if(foodName == "Firangi Veg Pot Pie"){
			price = 245;
			return price;
		}
		else if(foodName == "SLAY Caramel Macchiato"){
			price = 255;
			return price;
		}
		else if(foodName == "Behrouz Murgh Tikka"){
			price = 345;
			return price;
		}
		else if(foodName == "Faasos Potato Wedges"){
			price = 110;
			return price;
		}
		else if(foodName == "Oven Story Molten Lava"){
			price = 125;
			return price;
		}
		else if(foodName == "Lunchbox Paneer Thali"){
			price = 285;
			return price;
		}
		else if(foodName == "Good Bowl Chicken Kofta"){
			price = 295;
			return price;
		}
		else if(foodName == "Wendy's Veggie Burger"){
			price = 145;
			return price;
		}
		else if(foodName == "Sweet Truth Cupcake"){
			price = 160;
			return price;
		}
		else if(foodName == "Firangi Chicken Pasta"){
			price = 315;
			return price;
		}
		else if(foodName == "SLAY Iced Americano"){
			price = 185;
			return price;
		}
		else if(foodName == "Behrouz Raita"){
			price = 65;
			return price;
		}
		else if(foodName == "Faasos Falafel Wrap"){
			price = 195;
			return price;
		}
		else if(foodName == "Oven Story Corn Pizza"){
			price = 410;
			return price;
		}
		else if(foodName == "Lunchbox Ghee Poha"){
			price = 155;
			return price;
		}
		else if(foodName == "Good Bowl Dal Khichdi"){
			price = 210;
			return price;
		}
		else if(foodName == "Wendy's Chicken Nuggets"){
			price = 195;
			return price;
		}
		else if(foodName == "Sweet Truth Brownie"){
			price = 120;
			return price;
		}
		else if(foodName == "Firangi Veg Lasagna"){
			price = 325;
			return price;
		}
		else{
			price = 0;
			System.out.println("No food item found by this name");
		}
		return price;
	}
}