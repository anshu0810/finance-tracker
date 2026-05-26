package com.financetracker.finance_tracker.repository;
import com.financetracker.finance_tracker.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface CategoryRepository extends JpaRepository<Category,Long>{
}
