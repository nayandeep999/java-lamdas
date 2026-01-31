package com.java.lamdas.hotels;

import java.util.List;

public class Driver {

	public static void main(String[] args) {
		List<Hotels> fiveStarHotels = HotelService.filterFiveStarsHotels();
		// System.out.println(fiveStarHotels);

		List<Hotels> hotelLessThan2000 = HotelService.filterPricePerNightLessThan2000();
		// System.out.println(hotelLessThan2000);

		// using anonymous class
		List<Hotels> outputUsingAC = HotelService.filterHotels(new IFilterFunctionInterface() {

			@Override
			public boolean filter(Hotels hotel) {
				return hotel.getPricePerNight() >= 2000;
			}
		});
		System.out.println("outputUsingAC: " + outputUsingAC);

		// using lamdas
		List<Hotels> outputUsingLamda = HotelService.filterHotels((h) -> h.getPricePerNight() >= 2000);
		System.out.println("outputUsingLamda: " + outputUsingLamda);

		// using lamdas to filter by stars
		List<Hotels> outputByStars = HotelService.filterHotels((h) -> h.getStars().getRatingValue() >= 3);
		System.out.println("outputByStars: " + outputByStars);

	}

}
