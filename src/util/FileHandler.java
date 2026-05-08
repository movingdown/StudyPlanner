package util;

import model.Schedule;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 일정 데이터를 txt 파일로 저장 / 불러오기 하는 유틸 클래스
 *
 * 파일 형식 (한 줄당 하나의 일정):
 *   날짜|내용|완료여부
 *   예) 2026-05-08|자바 공부하기|false
 *
 * 외부 라이브러리 없이 사용할 수 있도록 단순 텍스트 형식을 사용한다.
 */
public class FileHandler {

    private static final String DIR_PATH = "data";
    private static final String FILE_PATH = "data/schedules.txt";
    private static final String DELIMITER = "\\|"; // split용 (정규식)
    private static final String JOIN = "|";

    /** 일정 리스트를 파일로 저장 */
    public static void save(List<Schedule> schedules) {
        // data 폴더가 없으면 생성
        File dir = new File(DIR_PATH);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Schedule s : schedules) {
                String line = s.getDate() + JOIN + s.getContent() + JOIN + s.isCompleted();
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("저장 중 오류 발생: " + e.getMessage());
        }
    }

    /** 파일에서 일정 리스트 불러오기 */
    public static List<Schedule> load() {
        List<Schedule> list = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return list; // 파일이 없으면 빈 리스트 반환
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(DELIMITER, -1);
                if (parts.length == 3) {
                    String date = parts[0];
                    String content = parts[1];
                    boolean completed = Boolean.parseBoolean(parts[2]);
                    list.add(new Schedule(date, content, completed));
                }
            }
        } catch (IOException e) {
            System.err.println("불러오기 중 오류 발생: " + e.getMessage());
        }
        return list;
    }
}
