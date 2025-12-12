package com.sportbemy.exe.Repository;


import com.sportbemy.exe.Entity.EntrenadorEquipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntrenadorEquipoRepository extends JpaRepository<EntrenadorEquipo, Long> { }