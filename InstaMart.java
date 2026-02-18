class InstaMart{
	static int price;
	
	static int getPrice(String foodName){
		if(foodName == "Amul Taaza Milk"){
			price = 62;
			return price;
		}
		else if(foodName == "Fortune Sunflower Oil"){
			price = 175;
			return price;
		}
		else if(foodName == "Aashirvaad Atta"){
			price = 325;
			return price;
		}
		else if(foodName == "Tata Salt"){
			price = 32;
			return price;
		}
		else if(foodName == "Maggi Noodles"){
			price = 185;
			return price;
		}
		else if(foodName == "Amul Salted Butter"){
			price = 65;
			return price;
		}
		else if(foodName == "Britannia Good Day"){
			price = 130;
			return price;
		}
		else if(foodName == "Coca-Cola"){
			price = 50;
			return price;
		}
		else if(foodName == "Lays Magic Masala"){
			price = 55;
			return price;
		}
		else if(foodName == "Nescafe Classic"){
			price = 210;
			return price;
		}
		else if(foodName == "Taj Mahal Tea"){
			price = 185;
			return price;
		}
		else if(foodName == "Daawat Basmati Rice"){
			price = 455;
			return price;
		}
		else if(foodName == "Everest Turmeric"){
			price = 45;
			return price;
		}
		else if(foodName == "MTR Poha"){
			price = 65;
			return price;
		}
		else if(foodName == "Kissan Fruit Jam"){
			price = 195;
			return price;
		}
		else if(foodName == "Kellogg's Corn Flakes"){
			price = 235;
			return price;
		}
		else if(foodName == "Heritage Paneer"){
			price = 110;
			return price;
		}
		else if(foodName == "Epigamia Blueberry Yogurt"){
			price = 95;
			return price;
		}
		else if(foodName == "Amul Cheese Slices"){
			price = 170;
			return price;
		}
		else if(foodName == "Dabur Honey"){
			price = 235;
			return price;
		}
		else if(foodName == "Tropicana Orange"){
			price = 135;
			return price;
		}
		else if(foodName == "Dairy Milk Silk"){
			price = 95;
			return price;
		}
		else if(foodName == "Ferrero Rocher"){
			price = 185;
			return price;
		}
		else if(foodName == "Saffola Oats"){
			price = 215;
			return price;
		}
		else if(foodName == "Haldiram Bhujia"){
			price = 135;
			return price;
		}
		else if(foodName == "Hershey's Choco Syrup"){
			price = 165;
			return price;
		}
		else if(foodName == "Act II Popcorn"){
			price = 45;
			return price;
		}
		else if(foodName == "Paper Boat Aam Panna"){
			price = 40;
			return price;
		}
		else if(foodName == "Saffola Gold Oil"){
			price = 185;
			return price;
		}
		else if(foodName == "Sunfeast Dark Fantasy"){
			price = 45;
			return price;
		}
		else if(foodName == "McCain French Fries"){
			price = 150;
			return price;
		}
		else if(foodName == "Real Cranberry Juice"){
			price = 165;
			return price;
		}
		else if(foodName == "Nutella Spread"){
			price = 460;
			return price;
		}
		else if(foodName == "Mother Dairy Curd"){
			price = 45;
			return price;
		}
		else if(foodName == "Thums Up"){
			price = 110;
			return price;
		}
		else if(foodName == "Bisleri Water"){
			price = 20;
			return price;
		}
		else if(foodName == "Bournvita"){
			price = 275;
			return price;
		}
		else if(foodName == "Red Label Tea"){
			price = 310;
			return price;
		}
		else if(foodName == "Yakult"){
			price = 105;
			return price;
		}
		else if(foodName == "Kinder Joy"){
			price = 50;
			return price;
		}
		else if(foodName == "Saffola Masala Oats"){
			price = 45;
			return price;
		}
		else if(foodName == "Kellogg's Chocos"){
			price = 195;
			return price;
		}
		else if(foodName == "Tropicana Apple Juice"){
			price = 135;
			return price;
		}
		else if(foodName == "Ching's Hakka Noodles"){
			price = 45;
			return price;
		}
		else if(foodName == "Amul Cheese Cubes"){
			price = 145;
			return price;
		}
		else if(foodName == "Nivea Soft Cream"){
			price = 225;
			return price;
		}
		else if(foodName == "Colgate MaxFresh"){
			price = 115;
			return price;
		}
		else if(foodName == "Whisper Choice"){
			price = 55;
			return price;
		}
		else if(foodName == "Ariel Matic Liquid"){
			price = 245;
			return price;
		}
		else if(foodName == "Vim Liquid"){
			price = 125;
			return price;
		}
		else if(foodName == "Lizol Floor Cleaner"){
			price = 110;
			return price;
		}
		else if(foodName == "Harpic Blue"){
			price = 105;
			return price;
		}
		else if(foodName == "Dettol Handwash"){
			price = 115;
			return price;
		}
		else if(foodName == "Dove Soap"){
			price = 195;
			return price;
		}
		else if(foodName == "Parachute Coconut Oil"){
			price = 135;
			return price;
		}
		else{
			price = 0;
			System.out.println("No food item found by this name");
		}
		return price;
	}
}