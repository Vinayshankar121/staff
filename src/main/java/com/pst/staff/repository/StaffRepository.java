package com.pst.staff.repository;

import com.pst.staff.entity.StaffEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StaffRepository extends JpaRepository<StaffEntity,Long> {
    StaffEntity findByEmail(String email);

    @Query(value = "SELECT a.name, a.department,a.designation,a.email,a.mobile, b.status, b.changed_at " +
            "FROM staff a " +
            "INNER JOIN status_history b ON a.staff_id = b.staff_id",
            nativeQuery = true)
    List<Object[]> getStaffStatus();

}
