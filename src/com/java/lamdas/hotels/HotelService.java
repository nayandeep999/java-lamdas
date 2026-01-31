package com.java.lamdas.hotels;

import java.util.ArrayList;
import java.util.List;

public class HotelService {

	public static List<Hotels> filterFiveStarsHotels() {

		List<Hotels> hotelsList = Hotels.createHotels();
		List<Hotels> filteredHotels = new ArrayList<Hotels>();

		for (Hotels hotel : hotelsList) {
			if (hotel.getStars() == HotelType.FIVE_STAR) {
				filteredHotels.add(hotel);
			}
		}

		return filteredHotels;

	}

	public static List<Hotels> filterPricePerNightLessThan2000() {

		List<Hotels> hotelsList = Hotels.createHotels();
		List<Hotels> filteredHotels = new ArrayList<Hotels>();

		for (Hotels hotel : hotelsList) {
			if (hotel.getPricePerNight() <= 2000) {
				filteredHotels.add(hotel);
			}
		}

		return filteredHotels;

	}

	// now instead of creating our own filter function and repeating the same code
	// over and over again.

	// we will create a function that accepts another function, so that the user can
	// pass their own filter condition.

	// if the above two functions we are repeating the same code of looping the
	// hotels list with just changing the filter condition.

	// to achieve this we must create our own functional interface
	// and should add this functional interface as our filter function's parameter

	public static List<Hotels> filterHotels(IFilterFunctionInterface filterFunc) {

		List<Hotels> hotelsList = Hotels.createHotels();
		List<Hotels> filteredHotels = new ArrayList<Hotels>();

		for (Hotels hotel : hotelsList) {
			if (filterFunc.filter(hotel)) {
				filteredHotels.add(hotel);
			}
		}

		return filteredHotels;

	}

}
