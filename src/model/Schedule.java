package model;

/**
 * 일정 1건을 표현하는 데이터 클래스 (Model)
 * - date: 날짜 (예: 2026-05-08)
 * - content: 일정 내용
 * - completed: 완료 여부
 */
public class Schedule {
    private String date;
    private String content;
    private boolean completed;

    public Schedule(String date, String content, boolean completed) {
        this.date = date;
        this.content = content;
        this.completed = completed;
    }

    public String getDate() {
        return date;
    }

    public String getContent() {
        return content;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
