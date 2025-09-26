package com.example.demo.DTO;

public class WorkTypeHelperCountDTO {
    private String workTypeName;
    private Long helpersCount;

    public WorkTypeHelperCountDTO(String workTypeName, Long helpersCount) {
        this.workTypeName = workTypeName;
        this.helpersCount = helpersCount;
    }

    public String getWorkTypeName() {
        return workTypeName;
    }

    public void setWorkTypeName(String workTypeName) {
        this.workTypeName = workTypeName;
    }

    public Long getHelpersCount() {
        return helpersCount;
    }

    public void setHelpersCount(Long helpersCount) {
        this.helpersCount = helpersCount;
    }
}
