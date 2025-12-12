
package com.sportbemy.exe.Repository;

import com.sportbemy.exe.Entity.Team;
import com.sportbemy.exe.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long>, JpaSpecificationExecutor<Team> {
    long countByCategory(Category category);
}
