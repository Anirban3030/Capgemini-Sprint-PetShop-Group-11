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

        jakarta.persistence.criteria.Path<?> path = root;
        Class<?> fieldType;
        try {
            if (field.contains(".")) {
                for (String part : field.split("\\.")) {
                    path = path.get(part);
                }
            } else {
                path = root.get(field);
            }
            fieldType = path.getJavaType();
        } catch (IllegalArgumentException e) {
            return cb.conjunction(); // Unknown field, skip filter
        }

        switch (operation != null ? operation.toLowerCase() : "eq") {
            case "gt":
                if (Number.class.isAssignableFrom(fieldType) || fieldType.isPrimitive()) {
                    return cb.gt(path.as(Double.class), Double.parseDouble(value));
                }
                return cb.greaterThan(path.as(String.class), value);
            case "lt":
                if (Number.class.isAssignableFrom(fieldType) || fieldType.isPrimitive()) {
                    return cb.lt(path.as(Double.class), Double.parseDouble(value));
                }
                return cb.lessThan(path.as(String.class), value);
            case "eq":
            default:
                if (Number.class.isAssignableFrom(fieldType) || fieldType.isPrimitive()) {
                    return cb.equal(path, Double.parseDouble(value));
                }
                if (fieldType.equals(Boolean.class) || fieldType.equals(boolean.class)) {
                    return cb.equal(path, Boolean.parseBoolean(value));
                }
                return cb.equal(path, value);
        }
    }
}
