# Study Planner

Java Swing 으로 만든 **간단한 학습 일정 관리 프로그램**입니다.
포트폴리오용으로 제작되었으며, Java 초보자도 코드를 따라 읽기 쉽도록 **MVC 구조**로 파일을 분리했습니다.

---

## 주요 기능

- 일정 **추가** : 날짜와 내용을 입력해 새 일정을 등록
- 일정 **삭제** : 표에서 선택 후 삭제 (확인 팝업 표시)
- 일정 **완료 토글** : 체크 / 해제 (✅ / ⬜ 로 표시)
- 일정 목록을 **JTable** 로 보기 좋게 표시
- **txt 파일 저장 / 불러오기** (`data/schedules.txt`)
- 프로그램 시작 시 저장된 일정 자동 불러오기
- 시스템 룩앤필 + 파스텔 톤 컬러로 깔끔한 UI

---

## 폴더 구조 (MVC)

```
StudyPlanner/
├── src/
│   ├── Main.java                       # 프로그램 진입점
│   ├── model/
│   │   ├── Schedule.java               # 일정 1건 데이터 클래스
│   │   └── ScheduleManager.java        # 일정 리스트 관리
│   ├── view/
│   │   └── MainFrame.java              # 메인 화면 (JFrame, JTable, 버튼)
│   ├── controller/
│   │   └── ScheduleController.java     # View ↔ Model 연결
│   └── util/
│       └── FileHandler.java            # txt 파일 저장 / 불러오기
├── data/
│   └── schedules.txt                   # (실행 후 자동 생성됨)
├── .vscode/
│   ├── launch.json                     # VS Code 실행 설정
│   └── settings.json
├── .gitignore
└── README.md
```

### 각 계층의 역할

| 계층 | 파일 | 설명 |
|------|------|------|
| **Model** | `Schedule`, `ScheduleManager` | 데이터를 표현하고 메모리에 보관 |
| **View** | `MainFrame` | 사용자에게 보여지는 화면 (Swing) |
| **Controller** | `ScheduleController` | 버튼 클릭 등 사용자 동작을 받아서 Model을 갱신하고 View를 다시 그림 |
| **Util** | `FileHandler` | 파일 입출력 (txt 저장 / 불러오기) |

---

## 저장 파일 형식

`data/schedules.txt` 에 한 줄에 하나의 일정이 저장됩니다.

```
날짜|내용|완료여부
```

예시:

```
2026-05-08|자바 공부하기|false
2026-05-09|알고리즘 문제 풀기|true
2026-05-10|포트폴리오 정리|false
```

> 외부 라이브러리 없이 표준 Java 만으로 동작하도록 단순한 **파이프(|) 구분 텍스트** 형식을 사용합니다.

---

## 실행 방법

### 사전 준비

- **JDK 11 이상** (권장: JDK 17)
  - 터미널에서 `java -version`, `javac -version` 으로 설치 확인

### 1) IntelliJ IDEA 에서 실행

1. IntelliJ 실행 → `File → Open` → `StudyPlanner` 폴더 선택
2. 좌측 프로젝트 트리에서 `src` 폴더 우클릭 → `Mark Directory as → Sources Root`
   (대부분의 경우 자동으로 인식됩니다)
3. `src/Main.java` 파일 열기
4. 클래스 이름 옆 ▶️(Run) 버튼 클릭, 또는 `Shift + F10`

### 2) VS Code 에서 실행

1. **확장 프로그램 설치**: *Extension Pack for Java* (Microsoft)
2. VS Code 에서 `StudyPlanner` 폴더를 열기 (`File → Open Folder`)
3. `src/Main.java` 를 열고 상단의 ▶️ Run 버튼 클릭, 또는 `F5`
4. (`.vscode/launch.json` 이 포함되어 있어 별도 설정 없이 바로 실행됩니다)

### 3) 터미널(명령줄) 에서 실행

```bash
# 프로젝트 루트(StudyPlanner)에서 실행
# 1) 컴파일 (bin 폴더에 .class 생성)
javac -d bin -sourcepath src src/Main.java

# 2) 실행
java -cp bin Main
```

> Windows PowerShell 에서도 동일한 명령으로 실행됩니다.

---

## 사용법

1. 프로그램을 실행하면 메인 창이 열립니다.
2. 상단 입력창에 **날짜(YYYY-MM-DD)** 와 **내용** 을 입력하고 `➕ 추가` 버튼을 누릅니다.
3. 표에서 일정을 선택한 뒤
   - `✔ 완료 토글` : 완료 / 미완료 상태 변경
   - `🗑 삭제` : 선택한 일정 삭제
4. `💾 저장` 버튼으로 `data/schedules.txt` 에 저장합니다.
5. `📂 불러오기` 버튼으로 저장된 일정을 다시 불러옵니다.
   (프로그램 시작 시에도 자동으로 불러옵니다)

---

## 화면 구성 미리보기

```
┌──────────────────────────────────────────────────────────┐
│  새 일정 추가                                             │
│  날짜 [2026-05-08]  내용 [자바 공부하기]   [➕ 추가]       │
├──────────────────────────────────────────────────────────┤
│  일정 목록                                                │
│  ┌──────────────┬──────────────────────────┬─────────┐  │
│  │   날짜       │            내용           │  완료   │  │
│  ├──────────────┼──────────────────────────┼─────────┤  │
│  │  2026-05-08  │ 자바 공부하기             │   ⬜    │  │
│  │  2026-05-09  │ 알고리즘 문제 풀기        │   ✅    │  │
│  └──────────────┴──────────────────────────┴─────────┘  │
├──────────────────────────────────────────────────────────┤
│   [✔ 완료 토글]  [🗑 삭제]  [💾 저장]  [📂 불러오기]      │
└──────────────────────────────────────────────────────────┘
```

---

## 학습 포인트 (초보자에게 도움될 만한 부분)

- Swing 의 기본 컴포넌트: `JFrame`, `JPanel`, `JTextField`, `JButton`, `JTable`
- 레이아웃 매니저: `BorderLayout`, `FlowLayout`
- 테이블 모델: `DefaultTableModel` 로 데이터 동적 관리
- 이벤트 처리: 람다식으로 작성하는 `ActionListener`
- 파일 입출력: `BufferedReader`, `BufferedWriter`
- **MVC 패턴**: 화면 / 데이터 / 흐름 제어를 분리해서 유지보수가 쉬워짐
- **EDT (Event Dispatch Thread)**: Swing GUI 는 `SwingUtilities.invokeLater` 안에서 시작

---

## 라이선스

MIT License — 자유롭게 사용, 수정, 배포 가능합니다.
