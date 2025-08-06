package com.leave.demo.domain;

import java.time.LocalDate;

public class LeavePeriod {
    private Long id;
    private LocalDate startDate; // Thursday
    private LocalDate endDate; // Tuesday

    public LeavePeriod() {
    }

    public LeavePeriod(Long id, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    @Override
    public String toString() {
        return "Period " + id + " (" + startDate + " to " + endDate + ")";
    }
}
