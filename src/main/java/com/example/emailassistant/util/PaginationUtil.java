package com.example.emailassistant.util;
import java.util.Set;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import com.example.emailassistant.exception.InvalidRequestException;
public final class PaginationUtil {
    private PaginationUtil() {
        // Private constructor to prevent instantiation
    }
    public static Pageable createPageable(int page, int size, String sortBy, String sortDir, Set<String> allowedSortFields) {
        if (!allowedSortFields.contains(sortBy)) {
            throw new InvalidRequestException("Invalid sort field: " + sortBy);
        }
        if (page < 0) {
            throw new InvalidRequestException("Page number cannot be negative");
        }
        if (size < 1 || size > 100) {
            throw new InvalidRequestException("Page size must be between 1 and 100");
        }
        if (!"asc".equalsIgnoreCase(sortDir) && !"desc".equalsIgnoreCase(sortDir)) {
            throw new InvalidRequestException("Sort direction must be 'asc' or 'desc'");
        }
        Sort.Direction direction = Sort.Direction.fromString(sortDir);
        Sort sort = Sort.by(direction, sortBy);
        if (!"id".equals(sortBy)) {
            sort = sort.and(Sort.by(Sort.Direction.DESC, "id"));
        }

        return PageRequest.of(page, size, sort);
    }
}
