package com.java.lamdas.hotels;

public enum HotelType {
	ONE_STAR(1), TWO_STAR(2), THREE_STAR(3), FOUR_STAR(4), FIVE_STAR(5);

	private final int ratingValue;

	HotelType(int ratingValue) {
		this.ratingValue = ratingValue;
	}

	public int getRatingValue() {
		return ratingValue;
	}
}
