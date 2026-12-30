package com.example.TMS.dto;

import com.example.TMS.Enum.Priority;

public class ResponceDTO {
    public Long id;
    public String Title;
    public String description;
    public Priority priority;

    public ResponceDTO (Long id, String title, String description, Priority priority) {
        this.id = id;
        this.Title = title;
        this.description = description;
        this.priority = priority;

    }

}
