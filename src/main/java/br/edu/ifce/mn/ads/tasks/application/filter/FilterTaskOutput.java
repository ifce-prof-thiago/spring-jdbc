package br.edu.ifce.mn.ads.tasks.application.filter;

import java.time.LocalDateTime;

public record FilterTaskOutput(Long id, String name, Boolean isCompleted, LocalDateTime createdAt) {
}
