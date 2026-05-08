package controller;

import model.Schedule;
import model.ScheduleManager;
import util.FileHandler;
import view.MainFrame;

import javax.swing.JOptionPane;
import java.util.List;

/**
 * View(MainFrame)와 Model(ScheduleManager) 사이를 연결하는 Controller.
 * 버튼 클릭 같은 사용자 동작이 들어오면, Model을 갱신하고 View를 다시 그린다.
 */
public class ScheduleController {

    private final MainFrame view;
    private final ScheduleManager manager;

    public ScheduleController(MainFrame view, ScheduleManager manager) {
        this.view = view;
        this.manager = manager;

        // 버튼 동작 연결 (람다 = 짧은 ActionListener)
        view.addButton.addActionListener(e -> addSchedule());
        view.deleteButton.addActionListener(e -> deleteSchedule());
        view.toggleButton.addActionListener(e -> toggleSchedule());
        view.saveButton.addActionListener(e -> saveToFile());
        view.loadButton.addActionListener(e -> loadFromFile());
    }

    /** 새 일정 추가 */
    private void addSchedule() {
        String date = view.dateField.getText().trim();
        String content = view.contentField.getText().trim();

        if (date.isEmpty() || content.isEmpty()) {
            JOptionPane.showMessageDialog(view, "날짜와 내용을 모두 입력하세요.",
                    "입력 오류", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!isValidDate(date)) {
            JOptionPane.showMessageDialog(view, "날짜 형식은 YYYY-MM-DD 입니다.\n예) 2026-05-08",
                    "입력 오류", JOptionPane.WARNING_MESSAGE);
            return;
        }

        manager.add(new Schedule(date, content, false));
        view.dateField.setText("");
        view.contentField.setText("");
        refreshTable();
    }

    /** 선택한 일정 삭제 */
    private void deleteSchedule() {
        int row = view.table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(view, "삭제할 일정을 먼저 선택하세요.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(view,
                "선택한 일정을 삭제하시겠습니까?", "삭제 확인", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            manager.remove(row);
            refreshTable();
        }
    }

    /** 선택한 일정의 완료 / 미완료 토글 */
    private void toggleSchedule() {
        int row = view.table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(view, "완료 상태를 변경할 일정을 선택하세요.");
            return;
        }
        manager.toggleCompleted(row);
        refreshTable();
    }

    /** 파일로 저장 */
    private void saveToFile() {
        FileHandler.save(manager.getAll());
        JOptionPane.showMessageDialog(view, "data/schedules.txt 에 저장되었습니다.");
    }

    /** 파일에서 불러오기 */
    private void loadFromFile() {
        List<Schedule> loaded = FileHandler.load();
        manager.setAll(loaded);
        refreshTable();
        JOptionPane.showMessageDialog(view, loaded.size() + "개의 일정을 불러왔습니다.");
    }

    /** 시작 시 자동 불러오기 + 화면 갱신 */
    public void initialLoad() {
        manager.setAll(FileHandler.load());
        refreshTable();
    }

    /** Model의 데이터를 JTable에 다시 그린다 */
    private void refreshTable() {
        view.tableModel.setRowCount(0); // 비우기
        for (Schedule s : manager.getAll()) {
            String mark = s.isCompleted() ? "완료" : "미완료";
            view.tableModel.addRow(new Object[]{s.getDate(), s.getContent(), mark});
        }
    }

    /** YYYY-MM-DD 형식 간단 검사 */
    private boolean isValidDate(String date) {
        return date.matches("\\d{4}-\\d{2}-\\d{2}");
    }
}
