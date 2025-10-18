package com.hexa.trs.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Component;

@Component
public class TicketDto {
    @NotBlank
    @NotNull
    @Size(max = 255)
    private String subject;

    @Size(max = 1000)
    private String issue;

    @NotNull
    @NotBlank
    private String priority;

    public String getSubject() {
        return subject;
    }

    public String getIssue() {
        return issue;
    }

    public String getPriority() {
        return priority;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setIssue(String issue) {
        this.issue = issue;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}