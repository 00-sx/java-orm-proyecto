package com.sportbemy.exe.spec;

import com.sportbemy.exe.Entity.User;
import org.springframework.data.jpa.domain.Specification;

public class UserSpecification {

    public static Specification<User> hasName(String name) {
        return (root, query, cb) ->
                (name == null || name.isEmpty()) ? null :
                        cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    public static Specification<User> hasEmail(String email) {
        return (root, query, cb) ->
                (email == null || email.isEmpty()) ? null :
                        cb.like(cb.lower(root.get("email")), "%" + email.toLowerCase() + "%");
    }

    public static Specification<User> hasRole(String role) {
        return (root, query, cb) ->
                (role == null || role.isEmpty()) ? null :
                        cb.equal(root.join("role").get("name"), role);
    }

    public static Specification<User> hasTeam(String teamName) {
        return (root, query, cb) -> {
            if (teamName == null || teamName.isEmpty()) return null;
            return cb.like(cb.lower(root.join("team").get("name")), "%" + teamName.toLowerCase() + "%");
        };
    }

    public static Specification<User> hasPlayerStatus(String playerStatus) {
        return (root, query, cb) -> {
            if (playerStatus == null || playerStatus.isEmpty()) return null;
            return cb.equal(cb.lower(root.get("playerStatus")), playerStatus.toLowerCase());
        };
    }

    public static Specification<User> byCriteria(String name, String email, String role, String teamName, String playerStatus) {
        return Specification.where(hasName(name))
                .and(hasEmail(email))
                .and(hasRole(role))
                .and(hasTeam(teamName))
                .and(hasPlayerStatus(playerStatus));
    }

    public static class UserSearchCriteria {
        private String name;
        private String email;
        private String role;
        private String teamName;
        private String playerStatus;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
        public String getTeamName() { return teamName; }
        public void setTeamName(String teamName) { this.teamName = teamName; }
        public String getPlayerStatus() { return playerStatus; }
        public void setPlayerStatus(String playerStatus) { this.playerStatus = playerStatus; }
    }
}


