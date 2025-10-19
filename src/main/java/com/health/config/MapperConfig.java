package com.health.config;

import com.health.dto.ProductDTO;
import com.health.model.product;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        // Mapear Category con Product
        modelMapper.typeMap(product.class, ProductDTO.class)
                .addMappings(mapper -> {
                    mapper.map(src -> src.getCategory().getId_category(), ProductDTO::setCategory);
                });
        modelMapper.typeMap(ProductDTO.class, product.class)
                .addMappings(mapper -> {
                    mapper.skip(product::setCategory);
                });

        // Mapear Family con Product
        modelMapper.typeMap(product.class, ProductDTO.class)
                .addMappings(mapper -> {
                    mapper.map(src -> src.getFamily().getId_family(), ProductDTO::setFamily);
                });
        modelMapper.typeMap(ProductDTO.class, product.class)
                .addMappings(mapper -> {
                    mapper.skip(product::setFamily);
                });

        // Mapear Laboratory con Product
        modelMapper.typeMap(product.class, ProductDTO.class)
                .addMappings(mapper -> {
                    mapper.map(src -> src.getLaboratory().getId_laboratory(), ProductDTO::setLaboratory);
                });
        modelMapper.typeMap(ProductDTO.class, product.class)
                .addMappings(mapper -> {
                    mapper.skip(product::setLaboratory);
                });

        return modelMapper;
    }
}
