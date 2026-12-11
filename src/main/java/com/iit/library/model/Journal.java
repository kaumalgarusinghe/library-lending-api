package com.iit.library.model;

public class Journal extends LibraryItem {

    private static final int LOAN_PERIOD_DAYS = 3;

    private int issueNumber;

    public Journal() {
    }

    public Journal(Long id, String title, int issueNumber) {
        super(id, title);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    @Override
    public int getLoanPeriodDays() {
        return LOAN_PERIOD_DAYS;
    }

    @Override
    public String getType() {
        return "JOURNAL";
    }
}