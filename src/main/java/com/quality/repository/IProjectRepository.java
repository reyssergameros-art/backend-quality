package com.quality.repository;

import com.quality.model.Project;

public interface IProjectRepository extends IGenericRepository<Project, Integer> {
    
    /**
     * Check if a Project with the given name exists.
     * @param name the name to check
     * @return true if exists, false otherwise
     */
    boolean existsByName(String name);
    
    /**
     * Check if a Project with the given name exists, excluding a specific ID.
     * Used for update operations to allow keeping the same name.
     * @param name the name to check
     * @param id the ID to exclude from the check
     * @return true if exists, false otherwise
     */
    boolean existsByNameAndIdProjectNot(String name, Integer id);
}
