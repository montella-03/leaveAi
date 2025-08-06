package com.leave.demo.domain;

import ai.timefold.solver.core.api.domain.solution.PlanningEntityCollectionProperty;
import ai.timefold.solver.core.api.domain.solution.PlanningScore;
import ai.timefold.solver.core.api.domain.solution.PlanningSolution;
import ai.timefold.solver.core.api.domain.solution.ProblemFactCollectionProperty;
import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;

import java.util.List;

@PlanningSolution
public class LeaveSchedule {
    @PlanningEntityCollectionProperty
    private List<Developer> developers;

    @ProblemFactCollectionProperty
    private List<LeavePeriod> leavePeriods;

    @PlanningScore
    private HardSoftScore score;

    public LeaveSchedule() {
    }

    public LeaveSchedule(List<Developer> developers, List<LeavePeriod> leavePeriods) {
        this.developers = developers;
        this.leavePeriods = leavePeriods;
    }

    public List<Developer> getDevelopers() {
        return developers;
    }

    public void setEmployees(List<Developer> developers) {
        this.developers = developers;
    }

    public List<LeavePeriod> getLeavePeriods() {
        return leavePeriods;
    }

    public void setLeavePeriods(List<LeavePeriod> leavePeriods) {
        this.leavePeriods = leavePeriods;
    }

    public HardSoftScore getScore() {
        return score;
    }

    public void setScore(HardSoftScore score) {
        this.score = score;
    }
}
