package com.sportbemy.exe.Repository;

import com.sportbemy.exe.Entity.User;
import com.sportbemy.exe.Entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {
    long countByPlayerStatus(String playerStatus);
    long countByRole(Role role);
    User findByEmail(String email);
}
