package net.datasa.exam2.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datasa.exam2.dto.TestDTO;
import net.datasa.exam2.entity.TestUserEntity;
import net.datasa.exam2.service.TestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
@Controller
public class TestController {

    private final TestService testService;

    /**
     * 시험 응시 페이지로 이동
     * @return test.html
     */
    @GetMapping("test")
    public String test(@ModelAttribute TestDTO dto, Model model) {
        model.addAttribute("dto", dto);
        return "test";
    }

    /**
     * 제출 처리 (채점 및 저장)
     * @param testDTO 응시자 정보 및 문풀 답
     * @param model
     * @return 제출 처리 완료 시, home.html 로 리다이렉트 / 이메일 중복이 있을 경우 test.html
     */
    @PostMapping("test")
    public String testProc(@ModelAttribute TestDTO testDTO, Model model){
        log.debug("응시 정보: {}", testDTO);

        try {
            testService.submitTest(testDTO);
            return "redirect:/";
        } catch (Exception e) {
            model.addAttribute("msg", e.getMessage());
            model.addAttribute("dto", testDTO);
            return "test";
        }

    }

    /**
     * 시험결과 페이지로 이동
     * 처음 진입하면 현재 저장된 모든 응시 결과를 날짜순으로 출력
     * @return list.html
     */
    @GetMapping("list")
    public String list(
            @RequestParam(value = "sort", required = false, defaultValue = "date") String sort,
            Model model) {
        List<TestUserEntity> entityList = testService.getAll(sort);

        model.addAttribute("userList", entityList);
        model.addAttribute("sort", sort);
        return "list";
    }

    /**
     * 응시 기록 삭제 페이지로 이동
     * @param examId 삭제하려는 유저 id
     * @param model
     * @return list.html
     */
    @GetMapping("delete")
    public String delete(
            @RequestParam("examId") Integer examId,
            Model model
    ) {
        TestUserEntity userEntity = testService.getOne(examId);
        model.addAttribute("user", userEntity);

        return "delete";
    }

    /**
     * 삭제 요청
     * @param examId 유저 id
     * @param password 입력한 비밀번호
     * @param ra 리다이렉트 시, 에러메세지와 유저id
     * @return 삭제완료 시, list.html / 삭제 실패 시, delete.html
     */
    @PostMapping("delete")
    public String deleteProc(
            @RequestParam("examId") Integer examId,
            @RequestParam("password") String password,
            RedirectAttributes ra
    ) {
        try {
            testService.delete(examId, password);
        } catch (Exception e) {
            // alert 메세지 (Model)
            ra.addFlashAttribute("error", e.getMessage());
            // 삭제화면으로 돌아갈 때 필요한 examId
            ra.addAttribute("examId", examId);
            return "redirect:/delete";
        }

        return "redirect:/list";
    }


}
