package com.quality.service.implement;

import com.quality.model.Priority;
import com.quality.repository.IGenericRepository;
import com.quality.repository.IPriorityRepository;
import com.quality.service.IPriorityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PriorityServiceImplement extends OperationsImplement<Priority, Integer> implements IPriorityService {
    private final IPriorityRepository repository;

    @Override
    protected IGenericRepository<Priority, Integer> getRepo() {
        return repository;
    }

    @Override
    protected String getResourceType() {
        return "Priority";
    }
}
