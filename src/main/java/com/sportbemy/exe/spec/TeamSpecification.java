package com.sportbemy.exe.spec;

import com.sportbemy.exe.Entity.Team;
import org.springframework.data.jpa.domain.Specification;

public class TeamSpecification {

    public static Specification<Team> hasName(String name) {
        return (root, query, cb) -> {
            if (name == null || name.isEmpty()) return null;
            return cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
        };
    }

    public static Specification<Team> hasCategory(String categoryName) {
        return (root, query, cb) -> {
            if (categoryName == null || categoryName.isEmpty()) return null;
            return cb.like(cb.lower(root.join("category").get("name")), "%" + categoryName.toLowerCase() + "%");
        };
    }

    // 🔥 NUEVO: filtro por categoryId (Long)
    public static Specification<Team> hasCategory(Long categoryId) {
        return (root, query, cb) -> {
            if (categoryId == null) return null;
            return cb.equal(root.get("category").get("id"), categoryId);
        };
    }

    // 🔥 NUEVO: filtro por trainerId (Long)
    public static Specification<Team> hasTrainer(Long trainerId) {
        return (root, query, cb) -> {
            if (trainerId == null) return null;
            return cb.equal(root.get("trainer").get("id"), trainerId);
        };
    }

    public static Specification<Team> hasStatus(Integer status) {
        return (root, query, cb) -> {
            if (status == null) return null;
            return cb.equal(root.get("status"), status);
        };
    }

    public static Specification<Team> byCriteria(String name, String categoryName, Integer status) {
        return Specification.where(hasName(name))
                .and(hasCategory(categoryName))
                .and(hasStatus(status));
    }

    public static class TeamSearchCriteria {
        private String name;
        private String categoryName;
        private Integer status;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getCategoryName() { return categoryName; }
        public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
        public Integer getStatus() { return status; }
        public void setStatus(Integer status) { this.status = status; }
    }
}
