package com.sportbemy.exe.spec;

import com.sportbemy.exe.Entity.AdministrativeRecord;
import org.springframework.data.jpa.domain.Specification;
import java.time.LocalDate;

public class AdministrativeRecordSpecification {

    public static Specification<AdministrativeRecord> hasDescription(String description) {
        return (root, query, cb) -> {
            if (description == null || description.isEmpty()) return null;
            return cb.like(cb.lower(root.get("description")), "%" + description.toLowerCase() + "%");
        };
    }

    public static Specification<AdministrativeRecord> hasType(String type) {
        return (root, query, cb) -> {
            if (type == null || type.isEmpty()) return null;
            return cb.like(cb.lower(root.get("type")), "%" + type.toLowerCase() + "%");
        };
    }

    public static Specification<AdministrativeRecord> hasStatus(String status) {
        return (root, query, cb) -> {
            if (status == null || status.isEmpty()) return null;
            return cb.equal(cb.lower(root.get("status")), status.toLowerCase());
        };
    }

    public static Specification<AdministrativeRecord> hasUser(String userName) {
        return (root, query, cb) -> {
            if (userName == null || userName.isEmpty()) return null;
            return cb.like(cb.lower(root.join("user").get("name")), "%" + userName.toLowerCase() + "%");
        };
    }

    public static Specification<AdministrativeRecord> hasDateBetween(LocalDate startDate, LocalDate endDate) {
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

    public static Specification<AdministrativeRecord> byCriteria(String description, String type, String status, String userName, LocalDate startDate, LocalDate endDate) {
        return Specification.where(hasDescription(description))
                .and(hasType(type))
                .and(hasStatus(status))
                .and(hasUser(userName))
                .and(hasDateBetween(startDate, endDate));
    }

    public static class AdministrativeRecordSearchCriteria {
        private String description;
        private String type;
        private String status;
        private String userName;
        private LocalDate startDate;
        private LocalDate endDate;

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public String getUserName() { return userName; }
        public void setUserName(String userName) { this.userName = userName; }
        public LocalDate getStartDate() { return startDate; }
        public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
        public LocalDate getEndDate() { return endDate; }
        public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    }
}