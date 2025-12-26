package net.datasa.exam2.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "exam2_answer")
@Entity
public class AnswerEntity {

    @Id
    @Column(name = "question_No")
    private Integer questionNo;

    @Column(name = "answer", nullable = false, length = 50)
    private String answer;

}
