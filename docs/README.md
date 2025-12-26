# 📘 scit 48기 백엔드 시험2: Spring Boot 시험 응시 웹

Spring Boot + Thymeleaf + JPA 기반으로 구현한
온라인 Java 시험 응시 & 채점 시스템

응시자는 시험을 제출하면 자동으로 채점되며,
시험 결과 목록을 조회 및 삭제할 수 있다.
---

## 1️⃣ 메인 페이지 (Home)
![img.png](img.png)

✔ 메인 페이지에서 두 가지 메뉴 제공
- 시험 응시
- 시험결과 조회

---
## 2️⃣ 시험 응시 (Exam)
![img_2.png](img_2.png)

📌 입력 항목
- 이름
- 이메일
- 비밀번호
- 1~5번 객관식/주관식 답안 입력

📌 유효성 검사

- 모든 항목 필수 입력
- JavaScript로 비어있을 경우 alert 출력

📌 채점 방식

- 정답 1개당 20점 (총 100점)
- 70점 이상 Pass
- 결과 DB 자동 저장

📌 중복 응시 방지

- 같은 이메일 재응시 불가
- alert 메시지 출력
- 기존 입력값 유지

---
## 3️⃣ 시험 결과 조회 (list)
- 지금까지 저장된 모든 응시 결과를 확인 가능 <br>

![img_3.png](img_3.png)

📌 정렬 기능 지원 및 URL 예시
- 응시일순 (default, /list?sort=date)
- 이름순 (/list?sort=name)
- 성적순 (/list?sort=score)

---
## 4️⃣ 응시 정보 삭제 (delete)
- 특정 응시 정보를 비밀번호 검증 후 삭제
![img_4.png](img_4.png)

📌 삭제 흐름
- 결과 목록에서 X 버튼 클릭
- 삭제 화면 이동
- 비밀번호 입력
- 삭제 버튼 클릭

📌 예외 처리
- 비밀번호 불일치 → alert 출력
- 삭제 실패 시 기존 화면 유지

---
## 🛠기술스택 (Tech Stack)

#### 🌐 Environment
<img src="https://img.shields.io/badge/IntelliJ%20IDEA-000000.svg?style=for-the-badge&logo=intellij-idea&logoColor=white"> <img src="https://img.shields.io/badge/git-%23F05033.svg?style=for-the-badge&logo=git&logoColor=white"> <img src="https://img.shields.io/badge/github-%23121011.svg?style=for-the-badge&logo=github&logoColor=white">

#### ⚙️ Backend
<img src="https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white"> <img src="https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=springboot&logoColor=white">

#### 💻 Frontend
<img src="https://img.shields.io/badge/html5-%23E34F26.svg?style=for-the-badge&logo=html5&logoColor=white"> <img src="https://img.shields.io/badge/css3-%231572B6.svg?style=for-the-badge&logo=css3&logoColor=white"> <img src="https://img.shields.io/badge/javascript-%23F7DF1E.svg?style=for-the-badge&logo=javascript&logoColor=black"> <img src="https://img.shields.io/badge/Thymeleaf-%23005F0F.svg?style=for-the-badge&logo=Thymeleaf&logoColor=white">

#### 🗄️ Database
<img src="https://img.shields.io/badge/mysql-%234479A1.svg?style=for-the-badge&logo=mysql&logoColor=white">












