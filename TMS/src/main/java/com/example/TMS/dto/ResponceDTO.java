package com.example.TMS.dto;

import com.example.TMS.Enum.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ResponceDTO {
    public Long id;
    @NotBlank
    @Size(min = 3)
    public String title;
    public String description;
    @NotNull
    public Priority priority;

    public ResponceDTO (Long id, String title, String description, Priority priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;

    }

}
