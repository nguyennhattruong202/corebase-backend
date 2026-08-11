package com.truong.corebase.repository;

import com.truong.corebase.entity.Campus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CampusRepository extends JpaRepository<Campus, UUID> {
}
