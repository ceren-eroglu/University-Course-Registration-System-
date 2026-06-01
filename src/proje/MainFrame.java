package proje;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;

public class MainFrame extends JFrame {

    private UniversitySystem system;

 
    private static final Color BG_DARK       = new Color(13, 17, 30);
    private static final Color BG_CARD       = new Color(22, 29, 48);
    private static final Color BG_CARD_HOVER = new Color(30, 40, 65);
    private static final Color ACCENT_GOLD   = new Color(212, 175, 55);
    private static final Color ACCENT_BLUE   = new Color(64, 140, 230);
    private static final Color TEXT_PRIMARY  = new Color(235, 238, 245);
    private static final Color TEXT_MUTED    = new Color(130, 145, 175);
    private static final Color DIVIDER       = new Color(35, 45, 70);

    public MainFrame() {
        system = new UniversitySystem();

        setTitle("EduParadigm · CEEnroll");
        setSize(1000, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setBackground(BG_DARK);

        
     
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(BG_DARK);
        setContentPane(root);

      
        root.add(buildSidebar(), BorderLayout.WEST);

       
        JPanel mainContent = new JPanel(new BorderLayout(0, 0));
        mainContent.setBackground(BG_DARK);
        mainContent.add(buildHeader(), BorderLayout.NORTH);
        mainContent.add(buildGrid(), BorderLayout.CENTER);
        mainContent.add(buildFooter(), BorderLayout.SOUTH);
        root.add(mainContent, BorderLayout.CENTER);
    }

    
    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // subtle gradient
                GradientPaint gp = new GradientPaint(0, 0, new Color(18, 24, 42), 0, getHeight(), new Color(10, 14, 26));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                // right border line
                g2.setColor(DIVIDER);
                g2.fillRect(getWidth() - 1, 0, 1, getHeight());
                g2.dispose();
            }
        };
        sidebar.setPreferredSize(new Dimension(200, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setOpaque(false);

      
        JPanel logoPanel = new JPanel();
        logoPanel.setOpaque(false);
        logoPanel.setLayout(new BoxLayout(logoPanel, BoxLayout.Y_AXIS));
        logoPanel.setBorder(BorderFactory.createEmptyBorder(32, 20, 28, 20));

        JLabel logoIcon = new JLabel("🎓") {
            { setFont(new Font("Dialog", Font.PLAIN, 38)); setAlignmentX(CENTER_ALIGNMENT); }
        };

        JLabel logoTitle = new JLabel("EduParadigm") {{
            setFont(loadFont("Georgia", Font.BOLD, 16));
            setForeground(ACCENT_GOLD);
            setAlignmentX(CENTER_ALIGNMENT);
        }};
        JLabel logoSub = new JLabel("CEEnroll v2.0") {{
            setFont(new Font("Monospaced", Font.PLAIN, 11));
            setForeground(TEXT_MUTED);
            setAlignmentX(CENTER_ALIGNMENT);
        }};

        logoPanel.add(logoIcon);
        logoPanel.add(Box.createVerticalStrut(8));
        logoPanel.add(logoTitle);
        logoPanel.add(Box.createVerticalStrut(3));
        logoPanel.add(logoSub);
        sidebar.add(logoPanel);

       
        sidebar.add(createSidebarDivider());
        sidebar.add(createNavSection("PEOPLE"));
        sidebar.add(createNavItem("👤", "Students"));
        sidebar.add(createNavItem("👨‍🏫", "Professors"));
        sidebar.add(createNavItem("🏛", "Departments"));

        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(createNavSection("ACADEMICS"));
        sidebar.add(createNavItem("📚", "Courses"));
        sidebar.add(createNavItem("📋", "Enrollments"));
        sidebar.add(createNavItem("📊", "Reports"));

        sidebar.add(Box.createVerticalGlue());
        sidebar.add(createSidebarDivider());

        JLabel version = new JLabel("© 2026 EduParadigm") {{
            setFont(new Font("Dialog", Font.PLAIN, 10));
            setForeground(TEXT_MUTED);
            setAlignmentX(CENTER_ALIGNMENT);
            setBorder(BorderFactory.createEmptyBorder(10, 0, 14, 0));
        }};
        sidebar.add(version);

        return sidebar;
    }

    private Component createSidebarDivider() {
        JPanel d = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                g.setColor(DIVIDER);
                g.fillRect(16, 0, getWidth() - 32, 1);
            }
        };
        d.setOpaque(false);
        d.setPreferredSize(new Dimension(200, 1));
        d.setMaximumSize(new Dimension(200, 1));
        return d;
    }

    private JLabel createNavSection(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Dialog", Font.BOLD, 9));
        l.setForeground(TEXT_MUTED);
        l.setBorder(BorderFactory.createEmptyBorder(16, 20, 4, 0));
        l.setAlignmentX(LEFT_ALIGNMENT);
        return l;
    }

    private JPanel createNavItem(String icon, String text) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(200, 36));
        p.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        p.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

        JLabel ic = new JLabel(icon) {{ setFont(new Font("Dialog", Font.PLAIN, 14)); }};
        JLabel tx = new JLabel(text) {{
            setFont(new Font("Dialog", Font.PLAIN, 13));
            setForeground(TEXT_MUTED);
        }};
        p.add(ic); p.add(tx);
        p.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { tx.setForeground(TEXT_PRIMARY); p.repaint(); }
            public void mouseExited(MouseEvent e)  { tx.setForeground(TEXT_MUTED);    p.repaint(); }
        });
        return p;
    }

   

    private JPanel buildHeader() {
        JPanel header = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(BG_DARK);
                g2.fillRect(0, 0, getWidth(), getHeight());
                
                GradientPaint gp = new GradientPaint(0, 0, ACCENT_GOLD, getWidth(), 0, new Color(64, 140, 230));
                g2.setPaint(gp);
                g2.fillRect(0, getHeight() - 2, getWidth(), 2);
                g2.dispose();
            }
        };
        header.setLayout(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(22, 28, 18, 28));

        JLabel title = new JLabel("University Registration System");
        title.setFont(loadFont("Georgia", Font.BOLD, 24));
        title.setForeground(TEXT_PRIMARY);

        JLabel subtitle = new JLabel("Manage students, courses, enrollments and academic records");
        subtitle.setFont(new Font("Dialog", Font.PLAIN, 12));
        subtitle.setForeground(TEXT_MUTED);

        JPanel titleGroup = new JPanel();
        titleGroup.setOpaque(false);
        titleGroup.setLayout(new BoxLayout(titleGroup, BoxLayout.Y_AXIS));
        titleGroup.add(title);
        titleGroup.add(Box.createVerticalStrut(4));
        titleGroup.add(subtitle);

        header.add(titleGroup, BorderLayout.WEST);

        return header;
    }

    private JPanel createBadge(String text, Color color) {
        JPanel badge = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 30));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
                g2.dispose();
            }
        };
        badge.setOpaque(false);
        badge.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        JLabel l = new JLabel(text);
        l.setFont(new Font("Monospaced", Font.BOLD, 11));
        l.setForeground(color);
        badge.add(l);
        return badge;
    }

   

    private JPanel buildGrid() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(BG_DARK);
        wrapper.setBorder(BorderFactory.createEmptyBorder(20, 24, 10, 24));

        JPanel grid = new JPanel(new GridLayout(4, 3, 14, 14));
        grid.setOpaque(false);

        
        Object[][] cards = {
            {"👤", "Add Student",     ACCENT_BLUE,                     (Runnable) this::addStudent},
            {"📚", "Add Course",      new Color(120, 80, 220),         (Runnable) this::addCourse},
            {"✅", "Enroll Student",  new Color(40, 180, 120),         (Runnable) this::enrollStudentToCourse},
            {"🗑", "Drop Course",     new Color(220, 80, 80),          (Runnable) this::dropStudentFromCourse},
            {"📄", "View Transcript", new Color(230, 160, 40),         (Runnable) this::viewTranscript},
            {"⏳", "View Waitlist",   new Color(80, 190, 200),         (Runnable) this::viewWaitlist},
            {"🎓", "Assign Grade",    new Color(200, 130, 40),         (Runnable) this::assignGrade},
            {"📊", "Admin Report",    new Color(160, 60, 160),         (Runnable) this::generateAdminReport},
            {"💾", "Save Data",       new Color(60, 160, 100),         (Runnable) this::saveData},
            {"📂", "Load Data",       new Color(60, 120, 200),         (Runnable) this::loadData},
            {"👨‍🏫", "Add Professor", new Color(180, 100, 60),         (Runnable) this::addProfessor},
            {"🏛", "Add Department",  new Color(100, 140, 60),         (Runnable) this::addDepartment},
        };

        for (Object[] card : cards) {
            grid.add(buildCard((String)card[0], (String)card[1], (Color)card[2], (Runnable)card[3]));
        }

        wrapper.add(grid, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel buildCard(String icon, String label, Color accent, Runnable action) {
        JPanel card = new JPanel() {
            private float hoverAlpha = 0f;
            private Timer fadeTimer;

            {
               
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) { animateTo(1f); setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); }
                    public void mouseExited(MouseEvent e)  { animateTo(0f); }
                    public void mouseClicked(MouseEvent e) { action.run(); }
                });
            }

            private void animateTo(float target) {
                if (fadeTimer != null) fadeTimer.stop();
                fadeTimer = new Timer(16, null);
                fadeTimer.addActionListener(ev -> {
                    hoverAlpha += (target - hoverAlpha) * 0.18f;
                    if (Math.abs(hoverAlpha - target) < 0.01f) { hoverAlpha = target; fadeTimer.stop(); }
                    repaint();
                });
                fadeTimer.start();
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            
                g2.setColor(BG_CARD);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);

             
                if (hoverAlpha > 0.01f) {
                    Color hc = new Color(
                        accent.getRed(), accent.getGreen(), accent.getBlue(),
                        (int)(hoverAlpha * 28)
                    );
                    g2.setColor(hc);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                }

                
                Color borderColor = hoverAlpha > 0.1f
                    ? new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), (int)(hoverAlpha * 180))
                    : DIVIDER;
                g2.setColor(borderColor);
                g2.setStroke(new BasicStroke(1.2f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);

                
                GradientPaint gp = new GradientPaint(0, 0, accent, getWidth(), 0,
                        new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 0));
                g2.setPaint(gp);
                float barAlpha = 0.35f + hoverAlpha * 0.65f;
                AlphaComposite ac = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, barAlpha);
                g2.setComposite(ac);
                g2.fillRoundRect(0, 0, getWidth(), 4, 4, 4);
                g2.setComposite(AlphaComposite.SrcOver);

                g2.dispose();
            }
        };

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(18, 16, 16, 16));

        JLabel iconLabel = new JLabel(icon) {{
            setFont(new Font("Dialog", Font.PLAIN, 28));
            setAlignmentX(LEFT_ALIGNMENT);
        }};

        JLabel textLabel = new JLabel(label) {{
            setFont(loadFont("Georgia", Font.BOLD, 13));
            setForeground(TEXT_PRIMARY);
            setAlignmentX(LEFT_ALIGNMENT);
        }};

        JLabel arrow = new JLabel("→") {{
            setFont(new Font("Dialog", Font.PLAIN, 12));
            setForeground(new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 180));
            setAlignmentX(LEFT_ALIGNMENT);
        }};

        card.add(iconLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(textLabel);
        card.add(Box.createVerticalStrut(4));
        card.add(arrow);

        return card;
    }

   

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(8, 28, 16, 28));

        JLabel left = new JLabel("EduParadigm University System  ·  All rights reserved © 2026");
        left.setFont(new Font("Dialog", Font.PLAIN, 11));
        left.setForeground(TEXT_MUTED);

        JLabel right = new JLabel("Java Swing  ·  Powered by OOP");
        right.setFont(new Font("Monospaced", Font.PLAIN, 10));
        right.setForeground(new Color(70, 85, 115));

        footer.add(left, BorderLayout.WEST);
        footer.add(right, BorderLayout.EAST);
        return footer;
    }

  

    private Font loadFont(String family, int style, int size) {
        return new Font(family, style, size);
    }

    private JTextField styledField() {
        JTextField field = new JTextField(20);
        field.setBackground(new Color(30, 38, 58));
        field.setForeground(TEXT_PRIMARY);
        field.setCaretColor(ACCENT_GOLD);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(DIVIDER, 1),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        field.setFont(new Font("Dialog", Font.PLAIN, 13));
        return field;
    }

   
    private String styledInput(String message) {
        JDialog dialog = new JDialog(this, "", true);
        dialog.setUndecorated(false);
        dialog.setSize(360, 160);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(DIVIDER, 1),
            BorderFactory.createEmptyBorder(20, 24, 16, 24)
        ));

        JLabel lbl = new JLabel(message);
        lbl.setFont(new Font("Dialog", Font.PLAIN, 13));
        lbl.setForeground(TEXT_PRIMARY);

        JTextField field = styledField();

        JButton ok = createStyledButton("OK", ACCENT_BLUE);

        String[] result = {null};
        ok.addActionListener(e -> { result[0] = field.getText(); dialog.dispose(); });
        field.addActionListener(e -> { result[0] = field.getText(); dialog.dispose(); });

        panel.add(lbl, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        panel.add(ok, BorderLayout.SOUTH);
        dialog.setContentPane(panel);
        dialog.setVisible(true);

        return result[0];
    }

    private JButton createStyledButton(String text, Color accent) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, accent, 0, getHeight(),
                        accent.darker());
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Dialog", Font.BOLD, 12));
                FontMetrics fm = g2.getFontMetrics();
                int tx = (getWidth() - fm.stringWidth(getText())) / 2;
                int ty = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), tx, ty);
                g2.dispose();
            }
        };
        btn.setPreferredSize(new Dimension(0, 34));
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

  
    private void styledMessage(String message) {
        JDialog dialog = new JDialog(this, "", true);
        dialog.setSize(400, 180);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new BorderLayout(10, 14));
        panel.setBackground(BG_CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(DIVIDER, 1),
            BorderFactory.createEmptyBorder(22, 24, 18, 24)
        ));

        JTextArea area = new JTextArea(message);
        area.setEditable(false);
        area.setBackground(BG_CARD);
        area.setForeground(TEXT_PRIMARY);
        area.setFont(new Font("Dialog", Font.PLAIN, 13));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        JButton ok = createStyledButton("Close", ACCENT_BLUE);
        ok.addActionListener(e -> dialog.dispose());

        panel.add(area, BorderLayout.CENTER);
        panel.add(ok, BorderLayout.SOUTH);
        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }

 

    private void addDepartment() {
        try {
            String idText = styledInput("Department ID:");
            if (isEmpty(idText)) return;
            String name = styledInput("Department Name:");
            if (isEmpty(name)) return;
            int id = Integer.parseInt(idText);
            system.addDepartment(id, name);
            styledMessage("Department added.");
        } catch (Exception e) { styledMessage("Invalid input."); }
    }

    private void addStudent() {
        try {
            String idText = styledInput("Student ID:");
            if (isEmpty(idText)) return;
            String name = styledInput("Student Name:");
            if (isEmpty(name)) return;
            String email = styledInput("Student Email:");
            if (isEmpty(email)) return;
            String gpaText = styledInput("GPA:");
            if (isEmpty(gpaText)) return;
            String standing = styledInput("Academic Standing:");
            if (isEmpty(standing)) return;
            int id = Integer.parseInt(idText);
            double gpa = Double.parseDouble(gpaText);
            for (Student s : system.getStudents()) {
                if (s.getUserId() == id) { styledMessage("Already have this ID"); return; }
            }
            system.addStudent(id, name, email, gpa, standing);
            styledMessage("Student added successfully.");
        } catch (NumberFormatException e) { styledMessage("ID and GPA must be numerical"); }
    }

    private void addProfessor() {
        try {
            String idText = styledInput("Professor ID:");
            if (isEmpty(idText)) return;
            String name = styledInput("Professor Name:");
            if (isEmpty(name)) return;
            String email = styledInput("Professor Email:");
            if (isEmpty(email)) return;
            int id = Integer.parseInt(idText);
            Professor professor = new Professor(id, name, email);
            system.getProfessors().add(professor);
            styledMessage("Professor added successfully.");
        } catch (Exception e) { styledMessage("Invalid input."); }
    }

    private void addCourse() {
        try {
            String idText = styledInput("Course ID:");
            if (isEmpty(idText)) return;
            String name = styledInput("Course Name:");
            if (isEmpty(name)) return;
            String capacityText = styledInput("Capacity:");
            if (isEmpty(capacityText)) return;
            String preText = styledInput("Prerequisite Course ID (-1 if none):");
            if (isEmpty(preText)) return;
            String schedule = styledInput("Schedule:");
            if (isEmpty(schedule)) return;
            int id = Integer.parseInt(idText);
            int capacity = Integer.parseInt(capacityText);
            int preId = Integer.parseInt(preText);
            for (Course c : system.getCourses()) {
                if (c.getCourseId() == id) { styledMessage("Already have this course ID."); return; }
            }
            Course prerequisite = null;
            if (preId != -1) {
                for (Course c : system.getCourses()) {
                    if (c.getCourseId() == preId) { prerequisite = c; break; }
                }
                if (prerequisite == null) { styledMessage("Prerequisite course not found."); return; }
            }
            Department selectedDept = null;
            if (!system.getDepartments().isEmpty()) {
                String deptIdText = styledInput("Department ID:");
                if (isEmpty(deptIdText)) return;
                int deptId = Integer.parseInt(deptIdText);
                for (Department d : system.getDepartments()) {
                    if (d.getDepartmentId() == deptId) { selectedDept = d; break; }
                }
                if (selectedDept == null) { styledMessage("Department not found."); return; }
            } else { styledMessage("No departments found. Add department first."); return; }
            system.addCourse(id, name, capacity, prerequisite, schedule, selectedDept);
            styledMessage("Course added successfully.");
        } catch (NumberFormatException e) { styledMessage("ID and Capacity must be numbers."); }
    }

    private void enrollStudentToCourse() {
        try {
            Student student = findStudent();
            if (student == null) return;
            Course course = findCourse();
            if (course == null) return;
            try {
                system.enrollStudent(student, course);
                styledMessage("Enrollment completed.");
            } catch (Exception ex) { styledMessage(ex.getMessage()); }
        } catch (Exception e) { styledMessage("error"); }
    }

    private void dropStudentFromCourse() {
        Student student = findStudent();
        if (student == null) return;
        Course course = findCourse();
        if (course == null) return;
        system.dropCourse(student, course);
        styledMessage("Course dropped.");
    }

    private void viewTranscript() {
        Student student = findStudent();
        if (student == null) return;
        styledMessage(system.getTranscriptText(student));
    }

    private void viewWaitlist() {
        Course course = findCourse();
        if (course == null) return;
        styledMessage(system.getWaitlistText(course));
    }

    private void assignGrade() {
        Student student = findStudent();
        if (student == null) return;
        Course course = findCourse();
        if (course == null) return;
        String grade = styledInput("Grade:");
        if (isEmpty(grade)) return;
        for (Enrollment e : system.getEnrollments()) {
            if (e.getStudent() == student && e.getCourse() == course) {
                e.assignGrade(grade);
                styledMessage("Grade assigned.");
                return;
            }
        }
        styledMessage("Enrollment not found.");
    }

    private void generateAdminReport() {
        String text = "━━━  Admin Report  ━━━\n\n";
        text += "Total Students:    " + system.getStudents().size()   + "\n";
        text += "Total Courses:     " + system.getCourses().size()    + "\n";
        text += "Total Enrollments: " + system.getEnrollments().size() + "\n\n";
        text += "Courses:\n";
        for (Course c : system.getCourses()) {
            text += "  • " + c.getCourseName()
                  + "  |  Cap: " + c.getCapacity()
                  + "  |  Enrolled: " + c.getEnrolledStudents().size() + "\n";
        }
        styledMessage(text);
    }

    private void saveData() { system.saveAllData(); styledMessage("Data saved."); }
    private void loadData() { system.loadAllData(); styledMessage("Data loaded."); }

    private Student findStudent() {
        String idText = styledInput("Student ID:");
        if (isEmpty(idText)) return null;
        int id = Integer.parseInt(idText);
        for (Student s : system.getStudents()) {
            if (s.getUserId() == id) return s;
        }
        styledMessage("Student not found.");
        return null;
    }

    private Course findCourse() {
        String idText = styledInput("Course ID:");
        if (isEmpty(idText)) return null;
        int id = Integer.parseInt(idText);
        for (Course c : system.getCourses()) {
            if (c.getCourseId() == id) return c;
        }
        styledMessage("Course not found.");
        return null;
    }

    private boolean isEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }
}
