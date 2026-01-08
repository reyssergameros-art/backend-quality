package com.quality.config;

import com.quality.model.Currency;
import com.quality.model.AccountType;
import com.quality.repository.ICurrencyRepository;
import com.quality.repository.IAccountTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * DataInitializationConfig initializes the database with default currency and account type data
 * when the application starts.
 */
@Configuration
@RequiredArgsConstructor
public class DataInitializationConfig {
    
    private final ICurrencyRepository currencyRepository;
    private final IAccountTypeRepository accountTypeRepository;
    
    /**
     * Initialize the database with default currencies and account types.
     */
    @Bean
    public ApplicationRunner initializeData() {
        return args -> {
            initializeCurrencies();
            initializeAccountTypes();
        };
    }
    
    /**
     * Initialize default currencies if they don't exist.
     */
    private void initializeCurrencies() {
        // Check if currencies already exist
        if (currencyRepository.existsByCode("PEN")) {
            return;
        }
        
        // Create default currencies
        currencyRepository.save(new Currency(null, "PEN", "Peruvian Soles", "S/."));
        currencyRepository.save(new Currency(null, "USD", "United States Dollar", "$"));
        currencyRepository.save(new Currency(null, "EUR", "Euro", "€"));
        currencyRepository.save(new Currency(null, "GBP", "British Pound", "£"));
        currencyRepository.save(new Currency(null, "JPY", "Japanese Yen", "¥"));
    }
    
    /**
     * Initialize default account types if they don't exist.
     */
    private void initializeAccountTypes() {
        // Check if account types already exist
        if (accountTypeRepository.existsByName("Savings")) {
            return;
        }
        
        // Create default account types
        accountTypeRepository.save(new AccountType(null, "Savings", "Standard savings account for storing funds"));
        accountTypeRepository.save(new AccountType(null, "Current", "Checking account for daily transactions"));
        accountTypeRepository.save(new AccountType(null, "CTS", "Severance compensation fund account (Compensación de Tiempo de Servicio)"));
        accountTypeRepository.save(new AccountType(null, "Investment", "Account designed for investment purposes"));
        accountTypeRepository.save(new AccountType(null, "Credit", "Credit account for borrowing"));
    }
}
