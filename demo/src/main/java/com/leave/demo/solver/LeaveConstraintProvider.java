package com.leave.demo.solver;

import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;
import ai.timefold.solver.core.api.score.stream.Constraint;
import ai.timefold.solver.core.api.score.stream.ConstraintFactory;
import ai.timefold.solver.core.api.score.stream.ConstraintProvider;
import ai.timefold.solver.core.api.score.stream.Joiners;
import com.leave.demo.domain.Developer;

import java.util.Objects;
import java.util.stream.Collectors;

public class LeaveConstraintProvider implements ConstraintProvider {
    @Override
    public Constraint[] defineConstraints(ConstraintFactory factory) {
        return new Constraint[]{
               exactlyThreeDevelopersPerPeriod(factory),
                noTwoFrontendDevelopers(factory),
                noTwoBackendDevelopers(factory),
                noTwoProjectManagers(factory),
                everyEmployeeTakesLeave(factory)
        };
    }

    // Soft constraint: Exactly three developers per leave period
    private Constraint exactlyThreeDevelopersPerPeriod(ConstraintFactory factory) {
        return factory.forEach(Developer.class)
                .groupBy(Developer::getLeavePeriod)
                .filter(Objects::nonNull)
                .penalize(HardSoftScore.ONE_SOFT)
                .asConstraint("Exactly three developers per leave period");

    }


    // Hard constraint: No two frontend developers on leave together
    private Constraint noTwoFrontendDevelopers(ConstraintFactory factory) {
        return factory.forEach(Developer.class)
                .filter(developer -> "Frontend".equals(developer.getRole()))
                .join(Developer.class,
                        Joiners.equal(Developer::getLeavePeriod),
                        Joiners.filtering((e1, e2) -> "Frontend".equals(e2.getRole()) && !e1.equals(e2)))
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("No two frontend developers");
    }

    // Hard constraint: No two backend developers on leave together
    private Constraint noTwoBackendDevelopers(ConstraintFactory factory) {
        return factory.forEach(Developer.class)
                .filter(developer -> "Backend".equals(developer.getRole()))
                .join(Developer.class,
                        Joiners.equal(Developer::getLeavePeriod),
                        Joiners.filtering((e1, e2) -> "Backend".equals(e2.getRole()) && !e1.equals(e2)))
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("No two backend developers");
    }

    // Hard constraint: No two project managers on leave together
    private Constraint noTwoProjectManagers(ConstraintFactory factory) {
        return factory.forEach(Developer.class)
                .filter(projectManager -> "ProjectManager".equals(projectManager.getRole()))
                .join(Developer.class,
                        Joiners.equal(Developer::getLeavePeriod),
                        Joiners.filtering((e1, e2) -> "ProjectManager".equals(e2.getRole()) && !e1.equals(e2)))
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("No two project managers");
    }

    // Hard constraint: Every employee must take leave (no null leavePeriod)
    private Constraint everyEmployeeTakesLeave(ConstraintFactory factory) {
        return factory.forEach(Developer.class)
                .filter(developer -> developer.getLeavePeriod() == null)
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("Every employee takes leave");
    }
}
