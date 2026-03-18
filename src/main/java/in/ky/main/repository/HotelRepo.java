package in.ky.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ky.main.entity.Hotel;

public interface HotelRepo extends JpaRepository<Hotel, String>{
	
	

}
