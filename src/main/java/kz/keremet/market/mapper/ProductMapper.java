package kz.keremet.market.mapper;

import kz.keremet.market.dto.catalog.CategoryDto;
import kz.keremet.market.dto.catalog.ProductDto;
import kz.keremet.market.model.catalog.Category;
import kz.keremet.market.model.catalog.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {

    @Mapping(target = "retailPrice", ignore = true)
    @Mapping(target = "corporatePrice", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Product toDomain(ProductDto productDto);

    ProductDto toDto(Product product);

    List<CategoryDto> toDtoList(List<Category> categories);

    List<Category> toDomainList(List<CategoryDto> dtos);
}