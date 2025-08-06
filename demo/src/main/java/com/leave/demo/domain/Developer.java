package com.leave.demo.domain;

import ai.timefold.solver.core.api.domain.entity.PlanningEntity;
import ai.timefold.solver.core.api.domain.lookup.PlanningId;
import ai.timefold.solver.core.api.domain.variable.PlanningVariable;

@PlanningEntity
public class Developer {
    @PlanningId
    private Long id;
    private String name;
    private String role; // "Frontend", "Backend", "TechLead", "ProjectManager"
    @PlanningVariable
    private LeavePeriod leavePeriod;

    public Developer() {
    }

    public Developer(Long id, String name, String role) {
        this.id = id;
        this.name = name;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public LeavePeriod getLeavePeriod() {
        return leavePeriod;
    }

    public void setLeavePeriod(LeavePeriod leavePeriod) {
        this.leavePeriod = leavePeriod;
    }

    @Override
    public String toString() {
        return name + " (" + role + ")";
    }
}
