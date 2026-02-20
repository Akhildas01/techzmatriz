package com.Techzmatrix.Website.Repository;

import com.Techzmatrix.Website.entity.Career;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CareerRepository extends JpaRepository<Career, Long> {}
