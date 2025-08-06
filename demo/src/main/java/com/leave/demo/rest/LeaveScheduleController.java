package com.leave.demo.rest;

import ai.timefold.solver.core.api.solver.SolverManager;
import com.leave.demo.domain.Developer;
import com.leave.demo.domain.LeavePeriod;
import com.leave.demo.domain.LeaveSchedule;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/schedule")
public class LeaveScheduleController {

    @Autowired
    private SolverManager<LeaveSchedule, String> solverManager;

    @GetMapping()
    public LeaveSchedule getSchedule() {
        // Generate test data
        List<Developer> developerList = Arrays.asList(
                new Developer(1L, "F1", "Frontend"),
                new Developer(2L, "F2", "Frontend"),
                new Developer(3L, "B1", "Backend"),
                new Developer(4L, "B2", "Backend"),
                new Developer(5L, "B3", "Backend"),
                new Developer(6L, "TL", "TechLead"),
                new Developer(7L, "PM1", "ProjectManager"),
                new Developer(8L, "PM2", "ProjectManager")
        );

        List<LeavePeriod> leavePeriods = Arrays.asList(
                new LeavePeriod(1L, LocalDate.of(2025, 8, 7), LocalDate.of(2025, 8, 12)),
                new LeavePeriod(2L, LocalDate.of(2025, 8, 14), LocalDate.of(2025, 8, 19)),
                new LeavePeriod(3L, LocalDate.of(2025, 8, 21), LocalDate.of(2025, 8, 26))
        );

        LeaveSchedule problem = new LeaveSchedule(developerList, leavePeriods);

        // Solve the problem
        try {
            return solverManager.solve("1", problem).getFinalBestSolution();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException("Solving failed", e);
        }
    }
}
