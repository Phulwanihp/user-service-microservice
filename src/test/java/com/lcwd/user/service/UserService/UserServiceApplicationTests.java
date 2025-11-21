package com.lcwd.user.service.UserService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.lcwd.user.service.UserService.Entities.Hotel;
import com.lcwd.user.service.UserService.externalServices.HotelService;

@SpringBootTest
class UserServiceApplicationTests {

	@Autowired
	private HotelService hotelService;
	
	@Test
	void contextLoads() {
	}
	
	@Test
	public void CreatingHotelTest()
	{
		Hotel hotel = new Hotel();
		hotel.setLocation("Near Krishna Mangal Parisar");
		hotel.setAbout("It is Veg Hotel");
		hotel.setName("Kishore Garden");
		hotelService.createHotel(hotel);
	}

}
