package view;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 * 메인 화면을 담당하는 View 클래스.
 *
 * - 상단: 날짜 / 내용 입력 + 추가 버튼
 * - 중앙: 일정 목록 JTable
 * - 하단: 완료 토글 / 삭제 / 저장 / 불러오기 버튼
 */
public class MainFrame extends JFrame {

    // 색상 테마 — 대비를 강하게 잡아서 경계가 또렷하게 보이도록 조정
    private static final Color BG_COLOR        = new Color(236, 240, 245);
    private static final Color PANEL_COLOR     = new Color(255, 255, 255);
    private static final Color BORDER_COLOR    = new Color(90, 110, 140);
    private static final Color TITLE_COLOR     = new Color(30, 50, 90);
    private static final Color HEADER_BG       = new Color(45, 75, 130);
    private static final Color HEADER_FG       = Color.WHITE;
    private static final Color GRID_COLOR      = new Color(170, 180, 195);
    private static final Color ROW_ALT_COLOR   = new Color(244, 247, 252);
    private static final Color SELECTION_BG    = new Color(255, 215, 130);
    private static final Color SELECTION_FG    = new Color(20, 20, 20);
    private static final Color FIELD_BORDER    = new Color(120, 135, 160);
    private static final Color TEXT_PRIMARY    = new Color(25, 30, 45);

    // 버튼 색상 (기능별로 구분해서 식별이 쉽도록)
    private static final Color BTN_ADD     = new Color(34, 139, 90);    // 진한 초록
    private static final Color BTN_TOGGLE  = new Color(60, 100, 170);   // 파랑
    private static final Color BTN_DELETE  = new Color(190, 55, 60);    // 빨강
    private static final Color BTN_SAVE    = new Color(85, 95, 115);    // 짙은 회색
    private static final Color BTN_LOAD    = new Color(85, 95, 115);    // 짙은 회색

    private static final Font FONT_BASE  = new Font("맑은 고딕", Font.PLAIN, 14);
    private static final Font FONT_BOLD  = new Font("맑은 고딕", Font.BOLD, 14);
    private static final Font FONT_TITLE = new Font("맑은 고딕", Font.BOLD, 16);
    private static final Font FONT_BTN   = new Font("맑은 고딕", Font.BOLD, 13);

    public JTextField dateField;
    public JTextField contentField;
    public JButton addButton;
    public JButton deleteButton;
    public JButton toggleButton;
    public JButton saveButton;
    public JButton loadButton;
    public JTable table;
    public DefaultTableModel tableModel;

    public MainFrame() {
        setTitle("Study Planner");
        setSize(820, 560);
        setMinimumSize(new Dimension(680, 440));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(12, 12));
        getContentPane().setBackground(BG_COLOR);
        ((JComponent) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(12, 12, 12, 12));

        add(createInputPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);
    }

    /** 상단 입력 영역 */
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panel.setBackground(PANEL_COLOR);
        panel.setBorder(titledBorder("새 일정 추가"));

        JLabel dateLabel = new JLabel("날짜 (YYYY-MM-DD):");
        dateLabel.setFont(FONT_BOLD);
        dateLabel.setForeground(TEXT_PRIMARY);
        panel.add(dateLabel);

        dateField = makeTextField(10);
        panel.add(dateField);

        JLabel contentLabel = new JLabel("내용:");
        contentLabel.setFont(FONT_BOLD);
        contentLabel.setForeground(TEXT_PRIMARY);
        panel.add(contentLabel);

        contentField = makeTextField(22);
        panel.add(contentField);

        addButton = makeButton("추가", BTN_ADD);
        panel.add(addButton);
        return panel;
    }

    /** 가운데 일정 목록 테이블 */
    private JScrollPane createTablePanel() {
        String[] columns = {"날짜", "내용", "완료"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel) {
            // 줄무늬 배경 — 행 구분이 잘 보이게 (완료 컬럼은 자체 렌더러가 색칠하므로 건너뜀)
            @Override
            public Component prepareRenderer(javax.swing.table.TableCellRenderer renderer,
                                             int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                if (column == 2) {
                    return c; // 완료 셀은 별도 색상 사용
                }
                if (!isRowSelected(row)) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : ROW_ALT_COLOR);
                    c.setForeground(TEXT_PRIMARY);
                } else {
                    c.setBackground(SELECTION_BG);
                    c.setForeground(SELECTION_FG);
                }
                return c;
            }
        };
        table.setRowHeight(32);
        table.setFont(FONT_BASE);
        table.setForeground(TEXT_PRIMARY);
        table.setShowGrid(true);
        table.setGridColor(GRID_COLOR);
        table.setIntercellSpacing(new Dimension(1, 1));
        table.setSelectionBackground(SELECTION_BG);
        table.setSelectionForeground(SELECTION_FG);
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_BOLD);
        header.setBackground(HEADER_BG);
        header.setForeground(HEADER_FG);
        header.setOpaque(true);
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(0, 34));
        header.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1));
        // L&F가 헤더 색을 덮어쓰는 경우 대비
        ((DefaultTableCellRenderer) header.getDefaultRenderer())
                .setHorizontalAlignment(SwingConstants.CENTER);
        UIManager.put("TableHeader.background", HEADER_BG);
        UIManager.put("TableHeader.foreground", HEADER_FG);

        // 가운데 정렬 (날짜)
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(center);

        // 완료 상태 셀 — "완료" 면 초록 배경, "미완료" 면 회색 배경으로 한눈에 식별
        table.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable t, Object value, boolean isSelected, boolean hasFocus,
                    int row, int column) {
                Component c = super.getTableCellRendererComponent(
                        t, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(SwingConstants.CENTER);
                setFont(FONT_BOLD);
                boolean done = "완료".equals(String.valueOf(value));
                if (isSelected) {
                    c.setBackground(SELECTION_BG);
                    c.setForeground(SELECTION_FG);
                } else if (done) {
                    c.setBackground(new Color(46, 160, 100));
                    c.setForeground(Color.WHITE);
                } else {
                    c.setBackground(new Color(220, 225, 232));
                    c.setForeground(new Color(80, 90, 105));
                }
                return c;
            }
        });

        table.getColumnModel().getColumn(0).setPreferredWidth(120);
        table.getColumnModel().getColumn(1).setPreferredWidth(480);
        table.getColumnModel().getColumn(2).setPreferredWidth(80);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(titledBorder("일정 목록"));
        scrollPane.getViewport().setBackground(Color.WHITE);
        return scrollPane;
    }

    /** 하단 버튼 영역 */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        panel.setBackground(PANEL_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));

        toggleButton = makeButton("완료 토글", BTN_TOGGLE);
        deleteButton = makeButton("삭제",     BTN_DELETE);
        saveButton   = makeButton("저장",     BTN_SAVE);
        loadButton   = makeButton("불러오기", BTN_LOAD);

        panel.add(toggleButton);
        panel.add(deleteButton);
        panel.add(saveButton);
        panel.add(loadButton);
        return panel;
    }

    /** 패널 공통 타이틀 보더 — 또렷한 외곽선 + 안쪽 패딩 */
    private Border titledBorder(String title) {
        Border line   = BorderFactory.createLineBorder(BORDER_COLOR, 1, true);
        Border padded = BorderFactory.createCompoundBorder(
                line, BorderFactory.createEmptyBorder(6, 10, 6, 10));
        return BorderFactory.createTitledBorder(
                padded, "  " + title + "  ",
                0, 0, FONT_TITLE, TITLE_COLOR);
    }

    /** 입력 필드 — 외곽선이 보이도록 직접 보더 지정 */
    private JTextField makeTextField(int columns) {
        JTextField tf = new JTextField(columns);
        tf.setFont(FONT_BASE);
        tf.setForeground(TEXT_PRIMARY);
        tf.setBackground(Color.WHITE);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(FIELD_BORDER, 1, true),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        return tf;
    }

    /** 기능별 색상의 버튼 — L&F가 배경색을 무시해도 항상 보이도록 직접 그린다 */
    private JButton makeButton(String text, Color bg) {
        JButton btn = new ColoredButton(text, bg);
        btn.setFont(FONT_BTN);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(bg.darker(), 1, true),
                BorderFactory.createEmptyBorder(8, 18, 8, 18)));
        return btn;
    }

    /** 룩앤필과 무관하게 항상 배경/글자색이 보이도록 직접 페인팅하는 버튼 */
    private static class ColoredButton extends JButton {
        private final Color base;
        private final Color hover;
        private final Color pressed;

        ColoredButton(String text, Color base) {
            super(text);
            this.base    = base;
            this.hover   = base.brighter();
            this.pressed = base.darker();
            setUI(new BasicButtonUI());
            setContentAreaFilled(false);
            setOpaque(false);
            setRolloverEnabled(true);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            Color fill = base;
            if (getModel().isPressed()) {
                fill = pressed;
            } else if (getModel().isRollover()) {
                fill = hover;
            }
            g2.setColor(fill);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
