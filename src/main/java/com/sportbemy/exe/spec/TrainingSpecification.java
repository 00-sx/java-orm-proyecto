package com.sportbemy.exe.spec;

import com.sportbemy.exe.Entity.Training;
import org.springframework.data.jpa.domain.Specification;
import java.time.LocalDate;

public class TrainingSpecification {

    public static Specification<Training> hasTitle(String title) {
        return (root, query, cb) -> {
            if (title == null || title.isEmpty()) return null;
            return cb.like(cb.lower(root.get("title")), "%" + title.toLowerCase() + "%");
        };
    }

    public static Specification<Training> hasCategory(String categoryName) {
        return (root, query, cb) -> {
            if (categoryName == null || categoryName.isEmpty()) return null;
            return cb.like(cb.lower(root.join("category").get("name")), "%" + categoryName.toLowerCase() + "%");
        };
    }

    public static Specification<Training> hasTeam(String teamName) {
        return (root, query, cb) -> {
            if (teamName == null || teamName.isEmpty()) return null;
            return cb.like(cb.lower(root.join("team").get("name")), "%" + teamName.toLowerCase() + "%");
        };
    }

    public static Specification<Training> hasDateBetween(LocalDate startDate, LocalDate endDate) {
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

    public static Specification<Training> byCriteria(String title, String categoryName, String teamName, LocalDate startDate, LocalDate endDate) {
        return Specification.where(hasTitle(title))
                .and(hasCategory(categoryName))
                .and(hasTeam(teamName))
                .and(hasDateBetween(startDate, endDate));
    }

    public static class TrainingSearchCriteria {
        private String title;
        private String categoryName;
        private String teamName;
        private LocalDate startDate;
        private LocalDate endDate;

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getCategoryName() { return categoryName; }
        public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
        public String getTeamName() { return teamName; }
        public void setTeamName(String teamName) { this.teamName = teamName; }
        public LocalDate getStartDate() { return startDate; }
        public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
        public LocalDate getEndDate() { return endDate; }
        public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    }
}