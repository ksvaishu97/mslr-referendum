package com.mslr.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mslr.model.SccCode;

public interface SccCodeRepository extends JpaRepository<SccCode, Long> {
    Optional<SccCode> findByCode(String code);
}
