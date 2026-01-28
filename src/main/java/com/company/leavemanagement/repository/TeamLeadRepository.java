package com.company.leavemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.company.leavemanagement.entity.TeamLead;

public interface TeamLeadRepository extends JpaRepository<TeamLead, Integer> {
}
