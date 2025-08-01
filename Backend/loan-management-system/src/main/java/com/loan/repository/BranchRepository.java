package com.loan.repository;

import com.loan.model.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Map;

public interface BranchRepository extends JpaRepository<Branch, Long> {
    @Query(value = "SELECT b.branch_id, b.branch_name, b.branch_address FROM branch b", nativeQuery = true)
    List<Map<String, Object>> findAllBranchTable();
}
