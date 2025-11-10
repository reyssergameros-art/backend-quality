package com.quality.service.implement;

import com.quality.exception.validation.DuplicateFieldException;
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

    @Override
    public Project save(Project project) {
        checkDuplicateName(project.getName(), null);
        return super.save(project);
    }

    @Override
    public Project update(Project project, Integer id) {
        checkDuplicateName(project.getName(), id);
        return super.update(project, id);
    }

    /**
     * Check if a Project with the given name already exists.
     * 
     * @param name the name to check
     * @param excludeId the ID to exclude from the check (null for save, id for update)
     * @throws DuplicateFieldException if a duplicate name is found
     */
    private void checkDuplicateName(String name, Integer excludeId) {
        boolean exists = (excludeId == null)
                ? repository.existsByName(name)
                : repository.existsByNameAndIdProjectNot(name, excludeId);

        if (exists) {
            throw new DuplicateFieldException("name", name);
        }
    }
}
