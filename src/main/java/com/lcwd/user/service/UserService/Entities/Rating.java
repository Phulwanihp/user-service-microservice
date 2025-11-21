package com.lcwd.user.service.UserService.Entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import com.lcwd.user.service.UserService.Entities.Hotel;



public class Rating {

	@Id
    private String ratingId;
    private String userId;
    private String hotelId;
    private int rating;
    private String feedback;
    
    @Transient
    private Hotel hotel;


public Hotel getHotel() {
    return hotel;
}

public void setHotel(Hotel hotel) {
    this.hotel = hotel;
}
    
    // Getter and Setter for ratingId
    public String getRatingId() {
        return ratingId;
    }

    public void setRatingId(String ratingId) {
        this.ratingId = ratingId;
    }

    // Getter and Setter for userId
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    // Getter and Setter for hotelId
    public String getHotelId() {
        return hotelId;
    }

    public void setHotelId(String hotelId) {
        this.hotelId = hotelId;
    }

    // Getter and Setter for rating
    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    // Getter and Setter for feedback
    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }
}
