package com.quality.service.implement;

import com.quality.exception.validation.DuplicateFieldException;
import com.quality.model.AccountType;
import com.quality.repository.IGenericRepository;
import com.quality.repository.IAccountTypeRepository;
import com.quality.service.IAccountTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountTypeServiceImplement extends OperationsImplement<AccountType, Integer> implements IAccountTypeService {
    private final IAccountTypeRepository repository;

    @Override
    protected IGenericRepository<AccountType, Integer> getRepo() {
        return repository;
    }

    @Override
    protected String getResourceType() {
        return "AccountType";
    }

    @Override
    public AccountType save(AccountType accountType) {
        checkDuplicateName(accountType.getName(), null);
        return super.save(accountType);
    }

    @Override
    public AccountType update(AccountType accountType, Integer id) {
        checkDuplicateName(accountType.getName(), id);
        return super.update(accountType, id);
    }

    /**
     * Check if an AccountType with the given name already exists.
     * 
     * @param name the name to check
     * @param excludeId the ID to exclude from the check (null for save, id for update)
     * @throws DuplicateFieldException if a duplicate name is found
     */
    private void checkDuplicateName(String name, Integer excludeId) {
        boolean exists = (excludeId == null)
                ? repository.existsByName(name)
                : repository.existsByNameAndIdAccountTypeNot(name, excludeId);

        if (exists) {
            throw new DuplicateFieldException("name", name);
        }
    }
}
