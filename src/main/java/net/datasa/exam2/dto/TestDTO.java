package net.datasa.exam2.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class TestDTO {

    // 응시자 정보
    private String name;
    private String email;
    private String password;

    // 시험 답안
    private String q1;
    private String q2;
    private String q3;
    private String q4;
    private String q5;

}
