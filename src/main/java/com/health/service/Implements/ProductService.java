package com.health.service.Implements;

import com.health.model.Patient;
import com.health.model.product;
import com.health.repository.IGenericRepository;
import com.health.repository.IPatientRepository;
import com.health.repository.IProductRepository;
import com.health.service.IPatientService;
import com.health.service.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService extends GenericService<product, Integer> implements IProductService {
    private final IProductRepository repo;
    @Override
    protected IGenericRepository<product, Integer> getRepo() {
        return repo;
    }
}
