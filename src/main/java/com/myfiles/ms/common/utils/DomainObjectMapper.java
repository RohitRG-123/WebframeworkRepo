package com.myfiles.ms.common.utils;

/**
 * Interface for mapping between domain objects and DTOs.
 *
 * @param <D> Domain type
 * @param <T> DTO type
 * @author ROHAN
 */
public interface DomainObjectMapper<D, T> {

    /**
     * Converts a DTO object to its corresponding domain object.
     *
     * @param dto the DTO object
     * @return the domain object
     */
    D toDomain(T dto);

    /**
     * Converts a domain object to its corresponding DTO.
     *
     * @param domain the domain object
     * @return the DTO object
     */
    T fromDomain(D domain);
}
