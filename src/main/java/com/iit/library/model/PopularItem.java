package com.iit.library.model;

public class PopularItem {

    private Long itemId;
    private String title;
    private String type;
    private long loanCount;

    public PopularItem() {
    }

    public PopularItem(Long itemId, String title, String type, long loanCount) {
        this.itemId = itemId;
        this.title = title;
        this.type = type;
        this.loanCount = loanCount;
    }

    public Long getItemId() { return itemId; }
    public void setItemId(Long itemId) { this.itemId = itemId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public long getLoanCount() { return loanCount; }
    public void setLoanCount(long loanCount) { this.loanCount = loanCount; }
}