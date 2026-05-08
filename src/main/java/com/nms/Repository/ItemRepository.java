package com.nms.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nms.entity.FoodItem;

@Repository
public interface ItemRepository extends JpaRepository<FoodItem, Long> {
	
	Optional<FoodItem> findByName(String Name);

}
