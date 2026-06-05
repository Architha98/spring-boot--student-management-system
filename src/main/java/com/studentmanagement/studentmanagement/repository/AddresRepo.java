package com.studentmanagement.studentmanagement.repository;

import com.studentmanagement.studentmanagement.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddresRepo extends JpaRepository<Address,Long> {
}
