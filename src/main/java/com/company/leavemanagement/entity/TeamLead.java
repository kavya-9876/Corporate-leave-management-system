package com.company.leavemanagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class TeamLead {

    @Id
    private Integer tlId;
    private String name;

    public Integer getTlId() { return tlId; }
    public void setTlId(Integer tlId) { this.tlId = tlId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
