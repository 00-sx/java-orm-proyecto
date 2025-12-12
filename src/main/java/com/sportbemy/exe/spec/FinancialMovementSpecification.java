package com.sportbemy.exe.spec;

import com.sportbemy.exe.Entity.FinancialMovement;
import org.springframework.data.jpa.domain.Specification;
import java.time.LocalDate;

public class FinancialMovementSpecification {

    public static Specification<FinancialMovement> hasDescription(String description) {
        return (root, query, cb) -> {
            if (description == null || description.isEmpty()) return null;
            return cb.like(cb.lower(root.get("description")), "%" + description.toLowerCase() + "%");
        };
    }

    public static Specification<FinancialMovement> hasType(String type) {
        return (root, query, cb) -> {
            if (type == null || type.isEmpty()) return null;
            return cb.equal(cb.lower(root.get("type")), type.toLowerCase());
        };
    }

    public static Specification<FinancialMovement> hasAmountBetween(Double minAmount, Double maxAmount) {
        return (root, query, cb) -> {
            if (minAmount == null && maxAmount == null) return null;
            if (minAmount != null && maxAmount != null) {
                return cb.between(root.get("amount"), minAmount, maxAmount);
            } else if (minAmount != null) {
                return cb.greaterThanOrEqualTo(root.get("amount"), minAmount);
            } else {
                return cb.lessThanOrEqualTo(root.get("amount"), maxAmount);
            }
        };
    }

    public static Specification<FinancialMovement> hasDateBetween(LocalDate startDate, LocalDate endDate) {
        return (root, query, cb) -> {
            if (startDate == null && endDate == null) return null;
            if (startDate != null && endDate != null) {
                return cb.between(root.get("date"), startDate, endDate);
            } else if (startDate != null) {
                return cb.greaterThanOrEqualTo(root.get("date"), startDate);
            } else {
                return cb.lessThanOrEqualTo(root.get("date"), endDate);
            }
        };
    }

    public static Specification<FinancialMovement> byCriteria(String description, String type, Double minAmount, Double maxAmount, LocalDate startDate, LocalDate endDate) {
        return Specification.where(hasDescription(description))
                .and(hasType(type))
                .and(hasAmountBetween(minAmount, maxAmount))
                .and(hasDateBetween(startDate, endDate));
    }

    public static class FinancialMovementSearchCriteria {
        private String description;
        private String type;
        private Double minAmount;
        private Double maxAmount;
        private LocalDate startDate;
        private LocalDate endDate;

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        public Double getMinAmount() { return minAmount; }
        public void setMinAmount(Double minAmount) { this.minAmount = minAmount; }
        public Double getMaxAmount() { return maxAmount; }
        public void setMaxAmount(Double maxAmount) { this.maxAmount = maxAmount; }
        public LocalDate getStartDate() { return startDate; }
        public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
        public LocalDate getEndDate() { return endDate; }
        public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    }
}