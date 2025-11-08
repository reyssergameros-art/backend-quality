package com.quality.service.implement;

import com.quality.model.Project;
import com.quality.repository.IGenericRepository;
import com.quality.repository.IProjectRepository;
import com.quality.service.IProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProjectServiceImplement extends OperationsImplement<Project, Integer> implements IProjectService {
    private final IProjectRepository repository;

    @Override
    protected IGenericRepository<Project, Integer> getRepo() {
        return repository;
    }

    @Override
    protected String getResourceType() {
        return "Project";
    }
}
