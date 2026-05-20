
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/loanservlet")
public class loanservlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Oracle DB credentials
    private static final String DB_URL = "jdbc:oracle:thin:@localhost:1521:XE";  // or use /XE for service name
    private static final String DB_USER = "system";
    private static final String DB_PASSWORD = "manager";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set content type
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get form values
        String accountNo = request.getParameter("account_no");
        String loanType = request.getParameter("loan_type");
        String loanAmount = request.getParameter("loan_amount");

        // Get current datetime in string format
        String appliedOn = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        try {
            // Load Oracle JDBC Driver
            Class.forName("oracle.jdbc.driver.OracleDriver");

            // Connect to database
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            // Prepare SQL Insert (match column names exactly)
            String sql = "INSERT INTO loanapplication (ACCOUNT_NUMBER, LOANTYPE, LOANAMOUNT, APPLIEDON) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, accountNo);
            ps.setString(2, loanType);
            ps.setString(3, loanAmount); // Treating as string as per your schema
            ps.setString(4, appliedOn);  // String format of current datetime

            int result = ps.executeUpdate();

            if (result > 0) {
                out.println("<h2 style='color:green;'>Loan Application Submitted Successfully!</h2>");
                
            } else {
                out.println("<h2 style='color:red;'>Failed to submit loan application.</h2>");
            }

            ps.close();
            con.close();

        } catch (ClassNotFoundException e) {
            out.println("<h2>Oracle JDBC Driver not found.</h2>");
        } catch (SQLException e) {
            out.println("<h2>Database error: " + e.getMessage() + "</h2>");
        } finally {
            out.close();
        }
    }
}
