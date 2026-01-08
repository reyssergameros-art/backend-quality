package com.quality.service.implement;

import com.quality.exception.validation.DuplicateFieldException;
import com.quality.model.Currency;
import com.quality.repository.IGenericRepository;
import com.quality.repository.ICurrencyRepository;
import com.quality.service.ICurrencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CurrencyServiceImplement extends OperationsImplement<Currency, Integer> implements ICurrencyService {
    private final ICurrencyRepository repository;

    @Override
    protected IGenericRepository<Currency, Integer> getRepo() {
        return repository;
    }

    @Override
    protected String getResourceType() {
        return "Currency";
    }

    @Override
    public Currency save(Currency currency) {
        checkDuplicateCode(currency.getCode(), null);
        return super.save(currency);
    }

    @Override
    public Currency update(Currency currency, Integer id) {
        checkDuplicateCode(currency.getCode(), id);
        return super.update(currency, id);
    }

    /**
     * Check if a Currency with the given code already exists.
     * 
     * @param code the code to check
     * @param excludeId the ID to exclude from the check (null for save, id for update)
     * @throws DuplicateFieldException if a duplicate code is found
     */
    private void checkDuplicateCode(String code, Integer excludeId) {
        boolean exists = (excludeId == null)
                ? repository.existsByCode(code)
                : repository.existsByCodeAndIdCurrencyNot(code, excludeId);

        if (exists) {
            throw new DuplicateFieldException("code", code);
        }
    }
}
