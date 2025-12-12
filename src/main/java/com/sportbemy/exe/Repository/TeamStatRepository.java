package com.sportbemy.exe.Repository;

import com.sportbemy.exe.Entity.TeamStat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamStatRepository extends JpaRepository<TeamStat, Long> { }