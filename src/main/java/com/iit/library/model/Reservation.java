package com.iit.library.model;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class Reservation {

    private Long id;

    @NotNull(message = "Member id is required")
    private Long memberId;

    @NotNull(message = "Item id is required")
    private Long itemId;

    private LocalDate reservedDate;

    public Reservation() {
    }

    public Reservation(Long id, Long memberId, Long itemId, LocalDate reservedDate) {
        this.id = id;
        this.memberId = memberId;
        this.itemId = itemId;
        this.reservedDate = reservedDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMemberId() {
        return memberId;
    }

    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public LocalDate getReservedDate() {
        return reservedDate;
    }

    public void setReservedDate(LocalDate reservedDate) {
        this.reservedDate = reservedDate;
    }
}