package com.institute.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.institute.model.StudentQuery;

public interface StudentQueryRepository 
        extends JpaRepository<StudentQuery, Long> {
}
