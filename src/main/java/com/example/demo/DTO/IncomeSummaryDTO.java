package com.example.demo.DTO;

public class IncomeSummaryDTO {
    private Double todayIncome;
    private Double weekIncome;
    private Double monthIncome;

    // constructor
    public IncomeSummaryDTO(Double todayIncome, Double weekIncome, Double monthIncome) {
        this.todayIncome = todayIncome != null ? todayIncome : 0.0;
        this.weekIncome = weekIncome != null ? weekIncome : 0.0;
        this.monthIncome = monthIncome != null ? monthIncome : 0.0;
    }

    // getters
    public Double getTodayIncome() { return todayIncome; }
    public Double getWeekIncome() { return weekIncome; }
    public Double getMonthIncome() { return monthIncome; }
}

