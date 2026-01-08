package com.quality.repository;

import com.quality.model.Currency;

public interface ICurrencyRepository extends IGenericRepository<Currency, Integer> {
    
    /**
     * Check if a Currency with the given code exists.
     * @param code the currency code to check
     * @return true if exists, false otherwise
     */
    boolean existsByCode(String code);
    
    /**
     * Check if a Currency with the given code exists, excluding a specific ID.
     * @param code the currency code to check
     * @param id the ID to exclude from the check
     * @return true if exists, false otherwise
     */
    boolean existsByCodeAndIdCurrencyNot(String code, Integer id);
    
    /**
     * Find a Currency by its code.
     * @param code the currency code
     * @return Currency if found, null otherwise
     */
    Currency findByCode(String code);
}
