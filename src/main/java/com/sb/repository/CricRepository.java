package com.sb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sb.model.Cricketers;

@Repository
public interface CricRepository extends JpaRepository<Cricketers,Integer> {

}
