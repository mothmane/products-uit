package com.othmane.products;

import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ProductsMapper {

    Product toDomain(ProductDTO productDTO);

    List<ProductDTO> toDomain(List<Product> all);
}
