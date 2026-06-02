package com.bai_03.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ProjectManagementController {

    @PostMapping("/projects")
    @PreAuthorize("hasRole('PO')")
    public String createProject() {

        return "Dự án mới đã được tạo bởi Product Owner.";
    }

    @PutMapping("/sprints/{id}")
    @PreAuthorize("hasRole('SM')")
    public String manageSprint(
            @PathVariable UUID id
    ) {

        return "Sprint " + id + " đã được quản lý.";
    }

    @PutMapping("/tasks/{taskId}/status")
    @PreAuthorize(
            "(hasRole('DEV') or hasRole('QA')) " +
                    "and @taskService.isTaskOwner(#taskId, authentication.name)"
    )
    public String updateTaskStatus(
            @PathVariable UUID taskId
    ) {

        return "Task updated";
    }

    @DeleteMapping("/tasks/{taskId}")
    @PreAuthorize(
            "hasRole('PO') " +
                    "or @taskService.isTaskOwner(#taskId, authentication.name)"
    )
    public String deleteTask(
            @PathVariable UUID taskId
    ) {

        return "Task deleted";
    }
}
