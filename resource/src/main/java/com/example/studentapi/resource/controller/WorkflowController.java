package com.example.studentapi.resource.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;

import com.example.studentapi.business.port.in.WorkflowUseCase;
import com.example.studentapi.business.dto.*;
import com.example.studentapi.persistence.entity.Workflow;

import java.util.Optional;

@RestController
@RequestMapping("/workflow")
public class WorkflowController {

    @Autowired
    private WorkflowUseCase workflowUseCase;

    // START WORKFLOW
    @PostMapping("/start")
    public ResponseEntity<Workflow> startWorkflow(
            @Valid @RequestBody StartWorkflowRequest request) {

        return ResponseEntity.ok(workflowUseCase.startWorkflow(request));
    }

    // GET WORKFLOW STATUS
    @GetMapping("/status/{workspaceId}/{requirementId}")
    public ResponseEntity<?> getStatus(
            @PathVariable Long workspaceId,
            @PathVariable Long requirementId) {

        Optional<Workflow> workflow =
                workflowUseCase.getLatestStatus(workspaceId, requirementId);

        return workflow.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // APPROVE / REWORK WORKFLOW
    @PostMapping("/approve")
    public ResponseEntity<Workflow> approveWorkflow(
            @Valid @RequestBody WorkflowApprovalRequest request) {

        return ResponseEntity.ok(workflowUseCase.approveWorkflow(request));
    }

    // GET ALL WORKFLOWS
    @GetMapping("/all")
    public ResponseEntity<?> getAllWorkflows() {
        return ResponseEntity.ok(workflowUseCase.getAllWorkflows());
    }

    // REVERT WORKFLOW VERSION
    @PostMapping("/revert")
    public ResponseEntity<Workflow> revertWorkflow(
            @RequestBody WorkflowRevertRequest request) {

        Workflow workflow = workflowUseCase.revertWorkflow(
                request.getWorkspaceId(),
                request.getRequirementId(),
                request.getVersion());

        return ResponseEntity.ok(workflow);
    }
}
