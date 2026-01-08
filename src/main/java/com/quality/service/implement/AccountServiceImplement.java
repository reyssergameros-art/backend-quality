package com.quality.service.implement;

import com.quality.exception.validation.DuplicateFieldException;
import com.quality.model.Account;
import com.quality.repository.IGenericRepository;
import com.quality.repository.IAccountRepository;
import com.quality.service.IAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountServiceImplement extends OperationsImplement<Account, Integer> implements IAccountService {
    private final IAccountRepository repository;

    @Override
    protected IGenericRepository<Account, Integer> getRepo() {
        return repository;
    }

    @Override
    protected String getResourceType() {
        return "Account";
    }

    @Override
    public Account save(Account account) {
        checkDuplicateDocumentNumber(account.getDocumentNumber(), null);
        checkDuplicateEmail(account.getEmail(), null);
        return super.save(account);
    }

    @Override
    public Account update(Account account, Integer id) {
        checkDuplicateDocumentNumber(account.getDocumentNumber(), id);
        checkDuplicateEmail(account.getEmail(), id);
        return super.update(account, id);
    }

    /**
     * Check if an Account with the given document number already exists.
     * 
     * @param documentNumber the document number to check
     * @param excludeId the ID to exclude from the check (null for save, id for update)
     * @throws DuplicateFieldException if a duplicate document number is found
     */
    private void checkDuplicateDocumentNumber(String documentNumber, Integer excludeId) {
        boolean exists = (excludeId == null)
                ? repository.existsByDocumentNumber(documentNumber)
                : repository.existsByDocumentNumberAndIdAccountNot(documentNumber, excludeId);

        if (exists) {
            throw new DuplicateFieldException("documentNumber", documentNumber);
        }
    }

    /**
     * Check if an Account with the given email already exists.
     * 
     * @param email the email to check
     * @param excludeId the ID to exclude from the check (null for save, id for update)
     * @throws DuplicateFieldException if a duplicate email is found
     */
    private void checkDuplicateEmail(String email, Integer excludeId) {
        boolean exists = (excludeId == null)
                ? repository.existsByEmail(email)
                : repository.existsByEmailAndIdAccountNot(email, excludeId);

        if (exists) {
            throw new DuplicateFieldException("email", email);
        }
    }
}
