package model;

import java.util.ArrayList;
import java.util.List;

/**
 * 여러 개의 Schedule을 관리하는 클래스 (Model)
 * - 추가, 삭제, 완료 토글 기능 제공
 * - 외부(Controller)에서 호출하여 사용
 */
public class ScheduleManager {

    private List<Schedule> schedules = new ArrayList<>();

    /** 새 일정 추가 */
    public void add(Schedule schedule) {
        schedules.add(schedule);
    }

    /** 인덱스로 일정 삭제 */
    public void remove(int index) {
        if (index >= 0 && index < schedules.size()) {
            schedules.remove(index);
        }
    }

    /** 완료 / 미완료 상태를 뒤집기 */
    public void toggleCompleted(int index) {
        if (index >= 0 && index < schedules.size()) {
            Schedule s = schedules.get(index);
            s.setCompleted(!s.isCompleted());
        }
    }

    /** 전체 일정 가져오기 */
    public List<Schedule> getAll() {
        return schedules;
    }

    /** 파일에서 불러온 일정으로 교체 */
    public void setAll(List<Schedule> list) {
        schedules.clear();
        schedules.addAll(list);
    }

    public int size() {
        return schedules.size();
    }
}
