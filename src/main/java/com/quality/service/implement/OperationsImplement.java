package com.quality.service.implement;

import com.quality.exception.NewModelNotFoundException;
import com.quality.repository.IGenericRepository;
import com.quality.service.IOperations;

import java.util.List;

public class OperationsImplement<T, ID> implements IOperations<T, ID> {
    protected IGenericRepository<T, ID> getRepo() {
        return null;
    }

    @Override
    public T save(T t) {
        return getRepo().save(t);
    }

    @Override
    public T update(T t, ID id) {
        getRepo().findById(id).orElseThrow(() -> new NewModelNotFoundException("ID NOT FOUND " + id));
        return getRepo().save(t);
    }

    @Override
    public List<T> findAll() {
        return getRepo().findAll();
    }

    @Override
    public T findById(ID id) {
        return getRepo().findById(id).orElseThrow(() -> new NewModelNotFoundException("ID NOT FOUND " + id));
    }

    @Override
    public void delete(ID id) {
        getRepo().findById(id).orElseThrow(() -> new NewModelNotFoundException("ID NOT FOUND " + id));
        getRepo().deleteById(id);
    }
}
