package com.health.service.Implements;

import com.health.model.family;
import com.health.model.product;
import com.health.repository.IFamilyRepository;
import com.health.repository.IGenericRepository;
import com.health.repository.IProductRepository;
import com.health.service.IFamilyService;
import com.health.service.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FamilyService extends GenericService<family, Integer> implements IFamilyService {
    private final IFamilyRepository repo;
    @Override
    protected IGenericRepository<family, Integer> getRepo() {
        return repo;
    }
}
