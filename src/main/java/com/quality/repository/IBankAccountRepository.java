package com.quality.repository;

import com.quality.model.BankAccount;
import java.util.List;

public interface IBankAccountRepository extends IGenericRepository<BankAccount, Integer> {
    
    /**
     * Check if a BankAccount with the given account number exists.
     * @param accountNumber the account number to check
     * @return true if exists, false otherwise
     */
    boolean existsByAccountNumber(String accountNumber);
    
    /**
     * Check if a BankAccount with the given account number exists, excluding a specific ID.
     * @param accountNumber the account number to check
     * @param id the ID to exclude from the check
     * @return true if exists, false otherwise
     */
    boolean existsByAccountNumberAndIdBankAccountNot(String accountNumber, Integer id);
    
    /**
     * Find all BankAccounts for a given Account ID.
     * @param idAccount the account ID
     * @return List of BankAccounts
     */
    List<BankAccount> findByAccount_IdAccount(Integer idAccount);
}
