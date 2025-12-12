package com.sportbemy.exe.spec;

import com.sportbemy.exe.Entity.Competition;
import org.springframework.data.jpa.domain.Specification;
import java.time.LocalDate;

public class CompetitionSpecification {

    public static Specification<Competition> hasName(String name) {
        return (root, query, cb) -> {
            if (name == null || name.isEmpty()) return null;
            return cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
        };
    }

    public static Specification<Competition> hasCategory(String categoryName) {
        return (root, query, cb) -> {
            if (categoryName == null || categoryName.isEmpty()) return null;
            return cb.like(cb.lower(root.join("category").get("name")), "%" + categoryName.toLowerCase() + "%");
        };
    }

    public static Specification<Competition> hasLocation(String location) {
        return (root, query, cb) -> {
            if (location == null || location.isEmpty()) return null;
            return cb.like(cb.lower(root.get("location")), "%" + location.toLowerCase() + "%");
        };
    }

    public static Specification<Competition> hasDateBetween(LocalDate startDate, LocalDate endDate) {
        return (root, query, cb) -> {
            if (startDate == null && endDate == null) return null;
            if (startDate != null && endDate != null) {
                return cb.between(root.get("startDate"), startDate, endDate);
            } else if (startDate != null) {
                return cb.greaterThanOrEqualTo(root.get("startDate"), startDate);
            } else {
                return cb.lessThanOrEqualTo(root.get("startDate"), endDate);
            }
        };
    }

    public static Specification<Competition> byCriteria(String name, String categoryName, String location, LocalDate startDate, LocalDate endDate) {
        return Specification.where(hasName(name))
                .and(hasCategory(categoryName))
                .and(hasLocation(location))
                .and(hasDateBetween(startDate, endDate));
    }

    public static class CompetitionSearchCriteria {
        private String name;
        private String categoryName;
        private String location;
        private LocalDate startDate;
        private LocalDate endDate;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getCategoryName() { return categoryName; }
        public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
        public String getLocation() { return location; }
        public void setLocation(String location) { this.location = location; }
        public LocalDate getStartDate() { return startDate; }
        public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
        public LocalDate getEndDate() { return endDate; }
        public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    }
}