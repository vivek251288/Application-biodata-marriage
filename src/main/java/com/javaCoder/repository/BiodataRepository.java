package com.javaCoder.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javaCoder.entity.Biodata;

public interface BiodataRepository extends JpaRepository<Biodata, Long> {

}
