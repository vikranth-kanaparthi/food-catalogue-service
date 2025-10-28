package com.ete.foodcatalogue.mapper;

import com.ete.foodcatalogue.dto.FoodItemDTO;
import com.ete.foodcatalogue.entity.FoodItem;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface FoodCatalogueMapper {
    FoodCatalogueMapper INSTANCE = Mappers.getMapper(FoodCatalogueMapper.class);

    FoodItem mapFoodItemDTOtoFoodItem(FoodItemDTO foodItemDTO);
    FoodItemDTO mapFoodItemToFoodItemDTO(FoodItem foodItem);
}
