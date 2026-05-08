package com.nms.Service;

import java.util.List;

import com.nms.entity.FoodItem;

public interface ItemService {
	
	public List<FoodItem> getAll();
	
	public FoodItem findItemByName();

}
