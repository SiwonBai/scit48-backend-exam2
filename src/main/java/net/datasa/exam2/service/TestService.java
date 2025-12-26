package net.datasa.exam2.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datasa.exam2.dto.TestDTO;
import net.datasa.exam2.entity.AnswerEntity;
import net.datasa.exam2.entity.TestUserEntity;
import net.datasa.exam2.repository.AnswerRepository;
import net.datasa.exam2.repository.TestUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Transactional
@Slf4j
@Service
public class TestService {

    private final AnswerRepository answerRepo;
    private final TestUserRepository testUserRepo;

    /**
     * 제출 처리 (채점 & 저장)
     *
     * @param testDTO
     * @return
     */
    public boolean submitTest(TestDTO testDTO) throws Exception {

        // 1. 이메일 중복 처리
        if (testUserRepo.existsByEmail(testDTO.getEmail())) {
            throw new Exception("이미 응시한 이메일입니다: " + testDTO.getEmail());
        }

        // 2. 채점 수행
        int score = grade(testDTO);

        // 3. 결과 판정
        boolean result = (score >= 70);

        // 4. DB 저장
        TestUserEntity entity = TestUserEntity.builder()
                .name(testDTO.getName())
                .email(testDTO.getEmail())
                .password(testDTO.getPassword())
                .q1(testDTO.getQ1())
                .q2(testDTO.getQ2())
                .q3(testDTO.getQ3())
                .q4(testDTO.getQ4())
                .q5(testDTO.getQ5())
                .score(score)
                .result(result)
                .build();

        testUserRepo.save(entity);

        return true;

    }

    /**
     * 점수 계산 로직
     *
     * @param testDTO 입력한 q1~q5
     * @return 계산된 점수
     */
    private int grade(TestDTO testDTO) {

        int score = 0;

        List<AnswerEntity> answerList = answerRepo.findAll();
        for (AnswerEntity ans : answerList) {
            switch (ans.getQuestionNo()) {
                case 1:
                    if (ans.getAnswer().equals(testDTO.getQ1())) score += 20;
                    break;
                case 2:
                    if (ans.getAnswer().equals(testDTO.getQ2())) score += 20;
                    break;
                case 3:
                    if (ans.getAnswer().equals(testDTO.getQ3())) score += 20;
                    break;
                case 4:
                    if (ans.getAnswer().equals(testDTO.getQ4())) score += 20;
                    break;
                case 5:
                    if (ans.getAnswer().equals(testDTO.getQ5())) score += 20;
                    break;
            }
        } // for

        return score;

    }

    /**
     * 시험 결과를 정렬된 형태로 보기
     *
     * @param sort 응시일순 : 날짜 오름차순
     *             이름순 : 이름 오름차순
     *             성적순 : 성적 내림차순
     * @return 정렬 결과에 해당하는 entity
     */
    public List<TestUserEntity> getAll(String sort) {
        switch (sort) {
            case "name":
                return testUserRepo.findAllByOrderByNameAsc();
            case "score":
                return testUserRepo.findAllByOrderByScoreDesc();
            default:
                return testUserRepo.findAllByOrderByExamDateAsc();
        }
    }

    /**
     * 일치하는 유저 정보 한 개 가져오기
     *
     * @param examId 유저 id
     * @return 해당 유저
     */
    public TestUserEntity getOne(Integer examId) {
        TestUserEntity entity = testUserRepo.findById(examId)
                .orElseThrow(() -> new EntityNotFoundException("일치하는 정보가 없습니다"));

        return entity;
    }

    /**
     * 삭제
     *
     * @param examId   유저 id
     * @param password 입력한 비밀번호
     * @throws Exception 유저가 존재하지 않는 경우, 비밀번호가 틀린 경우
     */
    public void delete(Integer examId, String password) throws Exception {
        TestUserEntity entity = testUserRepo.findById(examId)
                .orElseThrow(() -> new EntityNotFoundException("일치하는 정보가 없습니다"));

        if (!entity.getPassword().equals(password)) {
            throw new Exception("비밀번호가 틀립니다");
        }

        testUserRepo.delete(entity);
    }

}
