package com.quality.service.implement;

import com.quality.model.Status;
import com.quality.repository.IGenericRepository;
import com.quality.repository.IStatusRepository;
import com.quality.service.IStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StatusServiceImplement extends OperationsImplement<Status, Integer> implements IStatusService {
    private final IStatusRepository repository;

    @Override
    protected IGenericRepository<Status, Integer> getRepo() {
        return repository;
    }

    @Override
    protected String getResourceType() {
        return "Status";
    }
}
