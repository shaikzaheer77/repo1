package com.example.demo.model;

public class AdmissionResponse {
    private Long workflowInstanceId;
    private Admission admission;

    public AdmissionResponse(Long workflowInstanceId, Admission admission) {
        this.workflowInstanceId = workflowInstanceId;
        this.admission = admission;
    }

    public Long getWorkflowInstanceId() {
        return workflowInstanceId;
    }

    public void setWorkflowInstanceId(Long workflowInstanceId) {
        this.workflowInstanceId = workflowInstanceId;
    }

    public Admission getAdmission() {
        return admission;
    }

    public void setAdmission(Admission admission) {
        this.admission = admission;
    }
}
