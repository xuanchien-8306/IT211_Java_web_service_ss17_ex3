package com.bai_03.service;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service("taskService")
public class TaskService {

    private final Map<UUID, String> taskOwners =
            Map.of(
                    UUID.fromString("11111111-1111-1111-1111-111111111111"),
                    "dev1",

                    UUID.fromString("22222222-2222-2222-2222-222222222222"),
                    "qa1"
            );

    public boolean isTaskOwner(
            UUID taskId,
            String username
    ) {

        return username.equals(
                taskOwners.get(taskId)
        );
    }

    public String getTaskCreator(
            UUID taskId
    ) {

        return taskOwners.get(taskId);
    }
}
