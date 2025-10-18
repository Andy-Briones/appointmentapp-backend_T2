package com.health.service.Implements;

import com.health.model.category;
import com.health.model.product;
import com.health.repository.ICategoryRepository;
import com.health.repository.IGenericRepository;
import com.health.repository.IProductRepository;
import com.health.service.ICategoryService;
import com.health.service.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryService extends GenericService<category, Integer> implements ICategoryService {
    private final ICategoryRepository repo;
    @Override
    protected IGenericRepository<category, Integer> getRepo() {
        return repo;
    }
}
