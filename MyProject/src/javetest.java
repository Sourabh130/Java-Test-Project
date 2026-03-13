import java.sql.*;
class javatest {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/TEST";
        String user = "root";
        String password = "root";

        Connection conn = null;
        PreparedStatement pstmt = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DriverManager.getConnection(url, user, password);

            String insertSQL = "INSERT INTO employee (id, name, department, salary) VALUES (?, ?, ?, ?)";
            pstmt = conn.prepareStatement(insertSQL);

            pstmt.setInt(1, 101);
            pstmt.setString(2, "E1");
            pstmt.setString(3, "IT");
            pstmt.setInt(4, 50000);
            pstmt.executeUpdate();

            pstmt.setInt(1, 102);
            pstmt.setString(2, "E2");
            pstmt.setString(3, "Finance");
            pstmt.setInt(4, 60000);
            pstmt.executeUpdate();

            String updateSQL = "UPDATE employee SET salary = ? WHERE id = ?";
            pstmt = conn.prepareStatement(updateSQL);
            pstmt.setInt(1, 55000);
            pstmt.setInt(2, 101);
            pstmt.executeUpdate();

            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT * FROM employee");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                        ", Name: " + rs.getString("name") +
                        ", Dept: " + rs.getString("department") +
                        ", Salary: " + rs.getInt("salary"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
    }
}
