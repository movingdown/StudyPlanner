import controller.ScheduleController;
import model.ScheduleManager;
import view.MainFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * 프로그램 시작점 (Entry Point)
 * - 시스템 룩앤필 적용
 * - View, Model, Controller를 만들어 연결한 뒤 화면을 띄운다.
 */
public class Main {

    public static void main(String[] args) {
        // Nimbus 룩앤필 (없으면 시스템 기본 → cross-platform 순으로 fallback)
        // Windows L&F는 JButton 배경색을 무시하므로 Nimbus를 우선 적용
        try {
            boolean nimbusFound = false;
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    nimbusFound = true;
                    break;
                }
            }
            if (!nimbusFound) {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            }
        } catch (Exception ignored) {
            // 실패해도 기본값으로 동작
        }

        // Swing GUI는 EDT (이벤트 디스패치 스레드) 위에서 실행하는 것이 권장됨
        SwingUtilities.invokeLater(() -> {
            MainFrame view = new MainFrame();
            ScheduleManager manager = new ScheduleManager();
            ScheduleController controller = new ScheduleController(view, manager);

            controller.initialLoad();    // 저장된 일정 자동 불러오기
            view.setVisible(true);
        });
    }
}
