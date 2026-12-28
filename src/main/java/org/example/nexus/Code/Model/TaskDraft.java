package org.example.nexus.Code.Model;

import java.time.LocalDate;

public record TaskDraft(String title, String subject, String description, LocalDate deadline) {
}