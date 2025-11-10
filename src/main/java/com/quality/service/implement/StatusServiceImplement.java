package com.quality.service.implement;

import com.quality.exception.validation.DuplicateFieldException;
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

    @Override
    public Status save(Status status) {
        checkDuplicateName(status.getName(), null);
        return super.save(status);
    }

    @Override
    public Status update(Status status, Integer id) {
        checkDuplicateName(status.getName(), id);
        return super.update(status, id);
    }

    /**
     * Check if a Status with the given name already exists.
     * 
     * @param name the name to check
     * @param excludeId the ID to exclude from the check (null for save, id for update)
     * @throws DuplicateFieldException if a duplicate name is found
     */
    private void checkDuplicateName(String name, Integer excludeId) {
        boolean exists = (excludeId == null)
                ? repository.existsByName(name)
                : repository.existsByNameAndIdStatusNot(name, excludeId);

        if (exists) {
            throw new DuplicateFieldException("name", name);
        }
    }
}
