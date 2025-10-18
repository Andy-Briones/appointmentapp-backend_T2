package com.health.service.Implements;

import com.health.model.laboratory;
import com.health.model.product;
import com.health.repository.IGenericRepository;
import com.health.repository.ILaboratoryRepository;
import com.health.repository.IProductRepository;
import com.health.service.ILaboratoryService;
import com.health.service.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LaboratoryService extends GenericService<laboratory, Integer> implements ILaboratoryService {
    private final ILaboratoryRepository repo;
    @Override
    protected IGenericRepository<laboratory, Integer> getRepo() {
        return repo;
    }
}
