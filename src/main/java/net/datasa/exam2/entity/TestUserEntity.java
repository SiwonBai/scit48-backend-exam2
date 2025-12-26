package net.datasa.exam2.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDateTime;

@EntityListeners(AuditingEntityListener.class)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "exam2_user")
@Entity
public class TestUserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "exam_id")
    private Integer examId;   // exam_id

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Column(name = "email", nullable = false, length = 100)
    private String email;

    @Column(name = "password", nullable = false, length = 100)
    private String password;

    @Column(name = "q1", nullable = false, length = 10)
    private String q1;

    @Column(name = "q2", nullable = false, length = 10)
    private String q2;

    @Column(name = "q3", nullable = false, length = 10)
    private String q3;

    @Column(name = "q4", nullable = false, length = 50)
    private String q4;

    @Column(name = "q5", nullable = false, length = 50)
    private String q5;

    @Column(name = "result")
    private Boolean result;

    @Column(name = "score")
    private Integer score;

    @CreatedDate
    @Column(name = "exam_date", updatable = false)
    private LocalDateTime examDate;
}
