package com.quality.repository;

import com.quality.model.Account;

public interface IAccountRepository extends IGenericRepository<Account, Integer> {
    
    /**
     * Check if an Account with the given document number exists.
     * @param documentNumber the document number to check
     * @return true if exists, false otherwise
     */
    boolean existsByDocumentNumber(String documentNumber);
    
    /**
     * Check if an Account with the given document number exists, excluding a specific ID.
     * Used for update operations to allow keeping the same document number.
     * @param documentNumber the document number to check
     * @param id the ID to exclude from the check
     * @return true if exists, false otherwise
     */
    boolean existsByDocumentNumberAndIdAccountNot(String documentNumber, Integer id);

    /**
     * Check if an Account with the given email exists.
     * @param email the email to check
     * @return true if exists, false otherwise
     */
    boolean existsByEmail(String email);
    
    /**
     * Check if an Account with the given email exists, excluding a specific ID.
     * Used for update operations to allow keeping the same email.
     * @param email the email to check
     * @param id the ID to exclude from the check
     * @return true if exists, false otherwise
     */
    boolean existsByEmailAndIdAccountNot(String email, Integer id);
}
