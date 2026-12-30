package com.example.TMS.dto;

import com.example.TMS.Enum.Priority;

public class RequestDTO {
    private String Title;
    private String description;
    private Priority priority;

    public String getTitle() {
        return Title;
    }


    public String getDescription() {
        return description;
    }


    public Priority getPriority() {
        return priority;
    }


}
