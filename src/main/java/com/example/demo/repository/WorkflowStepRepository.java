package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.model.WorkflowStep;




@Repository
public interface WorkflowStepRepository extends JpaRepository<WorkflowStep, Long> {

    List<WorkflowStep> findByWorkflowDesignIdOrderByStepOrderAsc(Long workflowDesignId);

    WorkflowStep findFirstByWorkflowDesignIdOrderByStepOrderAsc(Long workflowDesignId);

    WorkflowStep findTopByWorkflowDesignIdAndStepOrderGreaterThanOrderByStepOrderAsc(Long workflowDesignId, int stepOrder);

    
    @Query("SELECT ws FROM WorkflowStep ws " +
            "WHERE ws.workflowDesign.id = :workflowDesignId " +
            "AND ws.stepOrder = (SELECT MIN(ws2.stepOrder) FROM WorkflowStep ws2 " +
                                "WHERE ws2.workflowDesign.id = :workflowDesignId " +
                                "AND ws2.stepOrder > :stepOrder)")
    WorkflowStep findNextStep(@Param("workflowDesignId") Long workflowDesignId, @Param("stepOrder") int stepOrder);
    
    
}
