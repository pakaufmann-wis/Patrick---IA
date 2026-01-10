package ui;

import db.DatabaseManager;
import logic.LevelSuggester;
import model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    private DatabaseManager db;

    // Form fields
    private JTextField txtName;
    private JTextField txtAge;
    private JTextField txtParentContact;
    private JTextField txtPlacementScore;
    private JTextField txtPriorExperience;
    private JTextField txtSuggestedLevel;
    private JTextField txtAssignedClass;
    private JTextArea txtProgressNote;

    private JTable table;
    private DefaultTableModel tableModel;

    private int selectedStudentId = -1;

    public MainFrame() {
        super("EasySpanish123 Student Management");
        db = new DatabaseManager();

        initComponents();
        loadStudentsIntoTable();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        // ====== FORM PANEL (TOP) ======
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;

        txtName = new JTextField(20);
        txtAge = new JTextField(5);
        txtParentContact = new JTextField(20);
        txtPlacementScore = new JTextField(5);
        txtPriorExperience = new JTextField(25);
        txtSuggestedLevel = new JTextField(10);
        txtAssignedClass = new JTextField(15);
        txtProgressNote = new JTextArea(3, 25);
        txtProgressNote.setLineWrap(true);
        txtProgressNote.setWrapStyleWord(true);

        txtSuggestedLevel.setEditable(false);

        int row = 0;
        addLabelAndField(formPanel, gbc, row++, "Name:", txtName);
        addLabelAndField(formPanel, gbc, row++, "Age (5–12):", txtAge);
        addLabelAndField(formPanel, gbc, row++, "Parent contact:", txtParentContact);
        addLabelAndField(formPanel, gbc, row++, "Placement score (0–100):", txtPlacementScore);
        addLabelAndField(formPanel, gbc, row++, "Prior experience:", txtPriorExperience);
        addLabelAndField(formPanel, gbc, row++, "Suggested level:", txtSuggestedLevel);
        addLabelAndField(formPanel, gbc, row++, "Assigned class:", txtAssignedClass);

        // Progress note (label + scroll)
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Progress note:"), gbc);

        gbc.gridx = 1;
        JScrollPane noteScroll = new JScrollPane(txtProgressNote);
        formPanel.add(noteScroll, gbc);

        // ====== BUTTONS PANEL (BOTTOM) ======
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnSuggest = new JButton("Suggest level");
        JButton btnSave = new JButton("Save / Add");
        JButton btnUpdate = new JButton("Update selected");
        JButton btnDelete = new JButton("Delete selected");
        JButton btnClear = new JButton("Clear form");

        buttonPanel.add(btnSuggest);
        buttonPanel.add(btnSave);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        // ====== TABLE (MIDDLE) ======
        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Name", "Age", "Level", "Class", "Parent contact"},
                0
        ) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };

        table = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(table);

        // ====== LAYOUT THE FRAME ======
        setLayout(new BorderLayout());
        add(formPanel, BorderLayout.NORTH);   // form at top
        add(tableScroll, BorderLayout.CENTER); // table in middle
        add(buttonPanel, BorderLayout.SOUTH); // buttons at bottom

        // ====== LISTENERS ======
        btnSuggest.addActionListener(e -> onSuggestLevel());
        btnSave.addActionListener(e -> onSave());
        btnUpdate.addActionListener(e -> onUpdate());
        btnDelete.addActionListener(e -> onDelete());
        btnClear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                onTableSelectionChanged();
            }
        });
    }

    private void addLabelAndField(JPanel panel, GridBagConstraints gbc, int row,
                                  String labelText, JComponent field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel(labelText), gbc);

        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    private void onSuggestLevel() {
        try {
            int age = Integer.parseInt(txtAge.getText().trim());
            int score = Integer.parseInt(txtPlacementScore.getText().trim());
            String prior = txtPriorExperience.getText().trim();

            if (age < 5 || age > 12) {
                JOptionPane.showMessageDialog(this,
                        "Age must be between 5 and 12.",
                        "Validation error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            String level = LevelSuggester.suggestLevel(age, score, prior);
            txtSuggestedLevel.setText(level);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid numbers for age and placement score.",
                    "Validation error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean validateForm() {
        String name = txtName.getText().trim();
        String ageText = txtAge.getText().trim();
        String contact = txtParentContact.getText().trim();

        if (name.isEmpty() || ageText.isEmpty() || contact.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Name, age, and parent contact are required.",
                    "Validation error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        try {
            int age = Integer.parseInt(ageText);
            if (age < 5 || age > 12) {
                JOptionPane.showMessageDialog(this,
                        "Age must be between 5 and 12.",
                        "Validation error",
                        JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Age must be a valid number.",
                    "Validation error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    private void onSave() {
        if (!validateForm()) return;

        String name = txtName.getText().trim();
        int age = Integer.parseInt(txtAge.getText().trim());
        String contact = txtParentContact.getText().trim();

        int score = 0;
        try {
            String scoreText = txtPlacementScore.getText().trim();
            if (!scoreText.isEmpty()) {
                score = Integer.parseInt(scoreText);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Placement score must be a number between 0 and 100.",
                    "Validation error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        String prior = txtPriorExperience.getText().trim();
        String suggested = txtSuggestedLevel.getText().trim();
        String assigned = txtAssignedClass.getText().trim();
        String progress = txtProgressNote.getText().trim();

        Student s = new Student(name, age, contact, score, prior, suggested, assigned, progress);
        db.addStudent(s);

        loadStudentsIntoTable();
        clearForm();
    }

    private void onUpdate() {
        if (selectedStudentId == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a student in the table to update.",
                    "No selection",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!validateForm()) return;

        String name = txtName.getText().trim();
        int age = Integer.parseInt(txtAge.getText().trim());
        String contact = txtParentContact.getText().trim();

        int score = 0;
        try {
            String scoreText = txtPlacementScore.getText().trim();
            if (!scoreText.isEmpty()) {
                score = Integer.parseInt(scoreText);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Placement score must be a number between 0 and 100.",
                    "Validation error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        String prior = txtPriorExperience.getText().trim();
        String suggested = txtSuggestedLevel.getText().trim();
        String assigned = txtAssignedClass.getText().trim();
        String progress = txtProgressNote.getText().trim();

        Student s = new Student(selectedStudentId, name, age, contact,
                score, prior, suggested, assigned, progress);
        db.updateStudent(s);

        loadStudentsIntoTable();
        clearForm();
    }

    private void onDelete() {
        if (selectedStudentId == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a student in the table to delete.",
                    "No selection",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this student?",
                "Confirm delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            db.deleteStudent(selectedStudentId);
            loadStudentsIntoTable();
            clearForm();
        }
    }

    private void onTableSelectionChanged() {
        int row = table.getSelectedRow();
        if (row == -1) {
            selectedStudentId = -1;
            return;
        }

        selectedStudentId = (int) tableModel.getValueAt(row, 0);

        // basic fields from table
        String name = (String) tableModel.getValueAt(row, 1);
        int age = (int) tableModel.getValueAt(row, 2);
        String level = (String) tableModel.getValueAt(row, 3);
        String assignedClass = (String) tableModel.getValueAt(row, 4);
        String contact = (String) tableModel.getValueAt(row, 5);

        // get full student for extra fields
        Student full = db.getAllStudents().stream()
                .filter(s -> s.getId() == selectedStudentId)
                .findFirst()
                .orElse(null);

        txtName.setText(name);
        txtAge.setText(String.valueOf(age));
        txtParentContact.setText(contact);
        txtSuggestedLevel.setText(level);
        txtAssignedClass.setText(assignedClass);

        if (full != null) {
            txtPlacementScore.setText(String.valueOf(full.getPlacementScore()));
            txtPriorExperience.setText(full.getPriorExperience());
            txtProgressNote.setText(full.getProgressNote());
        } else {
            txtPlacementScore.setText("");
            txtPriorExperience.setText("");
            txtProgressNote.setText("");
        }
    }

    private void clearForm() {
        selectedStudentId = -1;
        txtName.setText("");
        txtAge.setText("");
        txtParentContact.setText("");
        txtPlacementScore.setText("");
        txtPriorExperience.setText("");
        txtSuggestedLevel.setText("");
        txtAssignedClass.setText("");
        txtProgressNote.setText("");
        table.clearSelection();
    }

    private void loadStudentsIntoTable() {
        List<Student> students = db.getAllStudents();
        tableModel.setRowCount(0);

        for (Student s : students) {
            tableModel.addRow(new Object[]{
                    s.getId(),
                    s.getName(),
                    s.getAge(),
                    s.getSuggestedLevel(),
                    s.getAssignedClass(),
                    s.getParentContact()
            });
        }
    }
}