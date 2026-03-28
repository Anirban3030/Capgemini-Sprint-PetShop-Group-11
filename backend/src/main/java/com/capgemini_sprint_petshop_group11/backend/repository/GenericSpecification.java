package com.capgemini_sprint_petshop_group11.backend.repository;

import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

/**
 * Generic specification for filtering paginated results.
 * Supports gt (greater than), lt (less than), and eq (equals) operations.
 */
public class GenericSpecification<T> implements Specification<T> {

    private final String field;
    private final String operation;
    private final String value;

    public GenericSpecification(String field, String operation, String value) {
        this.field = field;
        this.operation = operation;
        this.value = value;
    }

    @Override
    public Predicate toPredicate(Root<T> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
        if (field == null || field.isBlank() || value == null || value.isBlank()) {
            return cb.conjunction();
        }

        Class<?> fieldType;
        try {
            fieldType = root.get(field).getJavaType();
        } catch (IllegalArgumentException e) {
            return cb.conjunction(); // Unknown field, skip filter
        }

        switch (operation != null ? operation.toLowerCase() : "eq") {
            case "gt":
                if (Number.class.isAssignableFrom(fieldType) || fieldType.isPrimitive()) {
                    return cb.gt(root.get(field), Double.parseDouble(value));
                }
                return cb.greaterThan(root.get(field), value);
            case "lt":
                if (Number.class.isAssignableFrom(fieldType) || fieldType.isPrimitive()) {
                    return cb.lt(root.get(field), Double.parseDouble(value));
                }
                return cb.lessThan(root.get(field), value);
            case "eq":
            default:
                if (Number.class.isAssignableFrom(fieldType) || fieldType.isPrimitive()) {
                    return cb.equal(root.get(field), Double.parseDouble(value));
                }
                return cb.equal(root.get(field), value);
        }
    }
}
