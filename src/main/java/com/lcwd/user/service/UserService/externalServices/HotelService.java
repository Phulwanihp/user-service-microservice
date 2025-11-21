package com.lcwd.user.service.UserService.externalServices;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.lcwd.user.service.UserService.Entities.Hotel;

@FeignClient(name ="HOTELSERVICE")
public interface HotelService {

	@GetMapping("/hotels/{userId}")
	public Hotel getHotel(@PathVariable String userId);
	
	@PostMapping("/hotels")
	public Hotel createHotel(@RequestBody Hotel hotel);
}
