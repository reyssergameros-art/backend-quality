package com.quality.repository;

import com.quality.model.AccountType;

public interface IAccountTypeRepository extends IGenericRepository<AccountType, Integer> {
    
    /**
     * Check if an AccountType with the given name exists.
     * @param name the account type name to check
     * @return true if exists, false otherwise
     */
    boolean existsByName(String name);
    
    /**
     * Check if an AccountType with the given name exists, excluding a specific ID.
     * @param name the account type name to check
     * @param id the ID to exclude from the check
     * @return true if exists, false otherwise
     */
    boolean existsByNameAndIdAccountTypeNot(String name, Integer id);
    
    /**
     * Find an AccountType by its name.
     * @param name the account type name
     * @return AccountType if found, null otherwise
     */
    AccountType findByName(String name);
}
