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

    // Create table if it doesn't exist
    private void createStudentsTableIfNeeded() {
        String sql = "CREATE TABLE IF NOT EXISTS students (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "age INTEGER NOT NULL," +
                "parent_contact TEXT NOT NULL," +
                "placement_score INTEGER," +
                "prior_experience TEXT," +
                "suggested_level TEXT," +
                "assigned_class TEXT," +
                "progress_note TEXT" +
                ")";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // Insert a student
    public void addStudent(Student s) {
        String sql = "INSERT INTO students " +
                "(name, age, parent_contact, placement_score, prior_experience, " +
                "suggested_level, assigned_class, progress_note) " +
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

    // Update a student
    public void updateStudent(Student s) {
        String sql = "UPDATE students SET " +
                "name = ?, age = ?, parent_contact = ?, placement_score = ?, " +
                "prior_experience = ?, suggested_level = ?, assigned_class = ?, progress_note = ? " +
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

    // Delete a student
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

    // Get all students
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

    // Search by name
    public List<Student> searchStudentsByName(String nameFragment) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE name LIKE ? ORDER BY name";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + nameFragment + "%");
            try (ResultSet rs = ps.executeQuery()) {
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
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
