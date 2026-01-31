package com.java.lamdas.hotels;

import java.util.ArrayList;
import java.util.List;

public class Hotels {

	private String name;
	private int pricePerNight;
	private HotelType stars;

	private Hotels(String name, int pricePerNight, HotelType stars) {
		this.name = name;
		this.pricePerNight = pricePerNight;
		this.stars = stars;
	}

	public Hotels() {

	}

	public String getName() {
		return name;
	}

	public int getPricePerNight() {
		return pricePerNight;
	}

	public HotelType getStars() {
		return stars;
	}

	// Factory method
	public static List<Hotels> createHotels() {
		List<Hotels> hotels = new ArrayList<>();

		hotels.add(new Hotels("Taj", 5000, HotelType.FIVE_STAR));
		hotels.add(new Hotels("Oberoi", 4500, HotelType.FIVE_STAR));
		hotels.add(new Hotels("Ibis", 2000, HotelType.THREE_STAR));
		hotels.add(new Hotels("Budget Inn", 1200, HotelType.TWO_STAR));

		return hotels;
	}

	@Override
	public String toString() {
		return "Hotels[" + "name='" + name + '\'' + ", pricePerNight=" + pricePerNight + ", stars=" + stars + ']';
	}
}
