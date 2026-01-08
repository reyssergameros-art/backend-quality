package com.quality.service.implement;

import com.quality.exception.validation.DuplicateFieldException;
import com.quality.model.BankAccount;
import com.quality.repository.IGenericRepository;
import com.quality.repository.IBankAccountRepository;
import com.quality.service.IBankAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BankAccountServiceImplement extends OperationsImplement<BankAccount, Integer> implements IBankAccountService {
    private final IBankAccountRepository repository;

    @Override
    protected IGenericRepository<BankAccount, Integer> getRepo() {
        return repository;
    }

    @Override
    protected String getResourceType() {
        return "BankAccount";
    }

    @Override
    public BankAccount save(BankAccount bankAccount) {
        checkDuplicateAccountNumber(bankAccount.getAccountNumber(), null);
        return super.save(bankAccount);
    }

    @Override
    public BankAccount update(BankAccount bankAccount, Integer id) {
        checkDuplicateAccountNumber(bankAccount.getAccountNumber(), id);
        return super.update(bankAccount, id);
    }

    @Override
    public List<BankAccount> findByAccountId(Integer idAccount) {
        return repository.findByAccount_IdAccount(idAccount);
    }

    /**
     * Check if a BankAccount with the given account number already exists.
     * 
     * @param accountNumber the account number to check
     * @param excludeId the ID to exclude from the check (null for save, id for update)
     * @throws DuplicateFieldException if a duplicate account number is found
     */
    private void checkDuplicateAccountNumber(String accountNumber, Integer excludeId) {
        boolean exists = (excludeId == null)
                ? repository.existsByAccountNumber(accountNumber)
                : repository.existsByAccountNumberAndIdBankAccountNot(accountNumber, excludeId);

        if (exists) {
            throw new DuplicateFieldException("accountNumber", accountNumber);
        }
    }
}
