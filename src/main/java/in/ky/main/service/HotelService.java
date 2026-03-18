package in.ky.main.service;

import java.util.List;

import in.ky.main.entity.Hotel;

public interface HotelService {
	
	Hotel create(Hotel hotel);
	List<Hotel> getAll();
	Hotel getById(String id);

}
