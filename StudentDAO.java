import java.sql.*;
import java.util.concurrent.Semaphore;

public class StudentDAO {
    private static final Semaphore semaphore = new Semaphore(3);
    public boolean addStudent(Student s) {
        try (Connection con = DBConnection.getConnection()) {
            return insertStudent(con, s);
        } catch (SQLException e) { System.out.println(e.getMessage()); return false; }
    }
    public boolean insertStudent(Connection con, Student s) {
        try { semaphore.acquire(); }
        catch (InterruptedException e) { Thread.currentThread().interrupt(); return false; }
        try (PreparedStatement ps = con.prepareStatement("INSERT INTO students (name,email,course,marks,city) VALUES (?,?,?,?,?)")) {
            ps.setString(1,s.name); ps.setString(2,s.email); ps.setString(3,s.course);
            ps.setDouble(4,s.marks); ps.setString(5,s.city);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { System.out.println(e.getMessage()); return false; }
        finally { semaphore.release(); }
    }
    public void displayAll() { display("SELECT * FROM students", null); }
    public void searchById(int id) { display("SELECT * FROM students WHERE student_id=?", id); }
    public void searchByCourse(String course) { display("SELECT * FROM students WHERE course=?", course); }
    public void above75() { display("SELECT * FROM students WHERE marks > 75", null); }
    public void below40() { display("SELECT * FROM students WHERE marks < 40", null); }
    private void display(String sql, Object value) {
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            if (value != null) ps.setObject(1,value);
            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    System.out.println(rs.getInt("student_id")+" | "+rs.getString("name")+" | "+rs.getString("email")+" | "+rs.getString("course")+" | "+rs.getDouble("marks")+" | "+rs.getString("city"));
                }
                if (!found) System.out.println("No students found");
            }
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }
    public void updateMarks(int id,double marks) {
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement("UPDATE students SET marks=? WHERE student_id=?")) {
            ps.setDouble(1,marks); ps.setInt(2,id);
            System.out.println(ps.executeUpdate()>0 ? "Marks updated" : "Student not found");
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }
    public void deleteStudent(int id) {
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement("DELETE FROM students WHERE student_id=?")) {
            ps.setInt(1,id);
            System.out.println(ps.executeUpdate()>0 ? "Student deleted" : "Student not found");
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }
    public void averageMarks() {
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement("SELECT AVG(marks) AS average FROM students"); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                double avg = rs.getDouble("average");
                System.out.println(rs.wasNull() ? "No marks available" : "Average marks: "+avg);
            }
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }
}
