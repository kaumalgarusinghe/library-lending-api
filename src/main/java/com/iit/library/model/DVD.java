package com.iit.library.model;

public class DVD extends LibraryItem {

    private static final int LOAN_PERIOD_DAYS = 7;

    private int runtimeMinutes;

    public DVD() {
    }

    public DVD(Long id, String title, int runtimeMinutes) {
        super(id, title);
        this.runtimeMinutes = runtimeMinutes;
    }

    public int getRuntimeMinutes() {
        return runtimeMinutes;
    }

    public void setRuntimeMinutes(int runtimeMinutes) {
        this.runtimeMinutes = runtimeMinutes;
    }

    @Override
    public int getLoanPeriodDays() {
        return LOAN_PERIOD_DAYS;
    }

    @Override
    public String getType() {
        return "DVD";
    }
}