package com.ete.foodcatalogue.service;

import com.ete.foodcatalogue.dto.FoodCataloguePage;
import com.ete.foodcatalogue.dto.FoodItemDTO;
import com.ete.foodcatalogue.dto.Restaurant;
import com.ete.foodcatalogue.entity.FoodItem;
import com.ete.foodcatalogue.mapper.FoodCatalogueMapper;
import com.ete.foodcatalogue.repo.FoodCatalogueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class FoodCatalogueService {
    @Autowired
    private FoodCatalogueRepository foodCatalogueRepository;

    @Autowired
    RestTemplate restTemplate;

    public FoodItemDTO saveFoodItem(FoodItemDTO foodItemDTO) {
        FoodItem savedFoodItem = foodCatalogueRepository.save(FoodCatalogueMapper.INSTANCE.mapFoodItemDTOtoFoodItem(foodItemDTO));
        return FoodCatalogueMapper.INSTANCE.mapFoodItemToFoodItemDTO(savedFoodItem);
    }

    public FoodCataloguePage getFoodCataloguePageDetails(Integer restaurantId) {
        //fetch foodItem list
        //fetch Restaurant details from Restaurant Service MS
        //add both of them to FoodCatalogue Page
        List<FoodItem> foodItemList = fetchFoodItemListFromDB(restaurantId);
        Restaurant restaurant = getRestaurantDetailsFromRestaurantMS(restaurantId);
        return createFoodCataloguePage(foodItemList,restaurant);
    }

    private FoodCataloguePage createFoodCataloguePage(List<FoodItem> foodItemList, Restaurant restaurant) {
        FoodCataloguePage foodCataloguePage = new FoodCataloguePage();
        foodCataloguePage.setFoodItemsList(foodItemList);
        foodCataloguePage.setRestaurant(restaurant);
        return foodCataloguePage;
    }

    private Restaurant getRestaurantDetailsFromRestaurantMS(Integer restaurantId) {
        return restTemplate.getForObject("https://RESTAURANT-SERVICE/restaurant/fetchById/"+restaurantId, Restaurant.class);
    }

    private List<FoodItem> fetchFoodItemListFromDB(Integer restaurantId) {
        return foodCatalogueRepository.findByRestaurantId(restaurantId);
    }


}
