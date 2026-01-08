package com.quality.service;

import com.quality.model.BankAccount;
import java.util.List;

public interface IBankAccountService extends IOperations<BankAccount, Integer> {
    
    /**
     * Find all BankAccounts for a given Account ID.
     * @param idAccount the account ID
     * @return List of BankAccounts
     */
    List<BankAccount> findByAccountId(Integer idAccount);
}
