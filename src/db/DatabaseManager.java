package db;

import model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:EasySpanish123.db";

    public DatabaseManager() {
        createStudentsTableIfNeeded();
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    private void createStudentsTableIfNeeded() {
        String sql = "CREATE TABLE IF NOT EXISTS students (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "age INTEGER NOT NULL," +
                "parent_contact TEXT NOT NULL," +
                "placement_score INTEGER NOT NULL," +
                "prior_experience TEXT," +
                "suggested_level TEXT," +
                "assigned_class TEXT NOT NULL," +
                "progress_note TEXT" +
                ")";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addStudent(Student s) {
        String sql = "INSERT INTO students " +
                "(name, age, parent_contact, placement_score, prior_experience, suggested_level, assigned_class, progress_note) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getParentContact());
            ps.setInt(4, s.getPlacementScore());
            ps.setString(5, s.getPriorExperience());
            ps.setString(6, s.getSuggestedLevel());
            ps.setString(7, s.getAssignedClass());
            ps.setString(8, s.getProgressNote());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateStudent(Student s) {
        String sql = "UPDATE students SET " +
                "name = ?, age = ?, parent_contact = ?, placement_score = ?, prior_experience = ?, " +
                "suggested_level = ?, assigned_class = ?, progress_note = ? " +
                "WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getParentContact());
            ps.setInt(4, s.getPlacementScore());
            ps.setString(5, s.getPriorExperience());
            ps.setString(6, s.getSuggestedLevel());
            ps.setString(7, s.getAssignedClass());
            ps.setString(8, s.getProgressNote());
            ps.setInt(9, s.getId());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY name";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("parent_contact"),
                        rs.getInt("placement_score"),
                        rs.getString("prior_experience"),
                        rs.getString("suggested_level"),
                        rs.getString("assigned_class"),
                        rs.getString("progress_note")
                );
                list.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("parent_contact"),
                            rs.getInt("placement_score"),
                            rs.getString("prior_experience"),
                            rs.getString("suggested_level"),
                            rs.getString("assigned_class"),
                            rs.getString("progress_note")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}