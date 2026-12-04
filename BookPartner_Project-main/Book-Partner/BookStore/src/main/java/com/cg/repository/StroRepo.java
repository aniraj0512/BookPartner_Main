package com.cg.repository; // Adjust package name to match your project

import com.cg.entity.stores;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StroRepo extends JpaRepository<stores, String> {
}