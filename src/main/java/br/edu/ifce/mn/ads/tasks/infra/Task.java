package br.edu.ifce.mn.ads.tasks.infra;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("tasks")
public record Task(
        @Id @Column("id") Long id,
        @Column("name") String name,
        @Column("is_completed") Boolean isCompleted,
        @Column("created_at") LocalDateTime createdAt
) {
}
