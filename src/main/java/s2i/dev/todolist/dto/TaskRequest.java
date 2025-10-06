package s2i.dev.todolist.dto;

import jakarta.validation.constraints.NotBlank;

public record TaskRequest(
        @NotBlank(message = "Title is mandatory")
        String title,

        String description,

        Boolean completed
) {}