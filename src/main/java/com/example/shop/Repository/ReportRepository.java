package com.example.shop.Repository;

import com.example.shop.Entity.Product;
import com.example.shop.Entity.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
}
