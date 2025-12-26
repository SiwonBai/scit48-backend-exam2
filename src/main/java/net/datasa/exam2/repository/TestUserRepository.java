package net.datasa.exam2.repository;

import net.datasa.exam2.entity.TestUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestUserRepository extends JpaRepository<TestUserEntity, Integer> {

    /**
     * 이메일 주소로 회원 존재 여부 확인
     * @param email 확인할 이메일 주소
     * @return 존재하면 true, 아니면 false
     */
    boolean existsByEmail(String email);

    /**
     * 시험 결과를 정렬된 형태로 보기
     *      응시일순 : 날짜 오름차순
     *      이름순 : 이름 오름차순
     *      성적순 : 성적 내림차순
     */
    List<TestUserEntity> findAllByOrderByNameAsc();

    List<TestUserEntity> findAllByOrderByScoreDesc();

    List<TestUserEntity> findAllByOrderByExamDateAsc();
}
