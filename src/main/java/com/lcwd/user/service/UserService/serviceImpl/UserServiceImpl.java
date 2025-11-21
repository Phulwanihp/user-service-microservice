package com.lcwd.user.service.UserService.serviceImpl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.lcwd.user.service.UserService.Entities.Rating;
import com.lcwd.user.service.UserService.Entities.Hotel;
import com.lcwd.user.service.UserService.Entities.User;
import com.lcwd.user.service.UserService.exceptions.ResourceNotFoundException;
import com.lcwd.user.service.UserService.externalServices.HotelService;
import com.lcwd.user.service.UserService.repositories.UserRepository;
import com.lcwd.user.service.UserService.services.UserService;

@Service
public class UserServiceImpl implements UserService{
	

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private RestTemplate restTemplate;
	
	@Autowired
	private HotelService hotelService;
	
	public User saveUser(User user) {
		// TODO Auto-generated method stub
	    String randomUserId = UUID.randomUUID().toString();
	    user.setUserId(randomUserId); 
	  		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUser() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}

	@Override
	public  User getUser(String userId) {
	
		 
		 // Fetch user from repository
		    User user = userRepository.findById(userId)
		        .orElseThrow(() -> new ResourceNotFoundException("User with given id not found on server: " + userId));

		    // Fetch ratings for the user (now deserialized correctly into Rating[])
		    String ratingsUrl = "http://RATINGSERVICE/ratings/users/" + user.getUserId();
		    Rating[] ratingsArray = restTemplate.getForObject(ratingsUrl, Rating[].class);
		    
		    
		    List<Rating> ratings = Arrays.asList(ratingsArray);

		    // For each rating, fetch the hotel info by hotelId
		    ratings.forEach(rating -> {
		       
		        Hotel hotel = hotelService.getHotel(rating.getHotelId());
		        rating.setHotel(hotel);
		        
		    });

		    user.setRatings(ratings);
		    return user;
		 
	}

	@Override
	public User updateUser(String userId, User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean deleteUser(String userId) {
		// TODO Auto-generated method stub
		 if (userRepository.existsById(userId)) {
	            userRepository.deleteById(userId);
	            return true;
	        }
	        return false;
	}

}
