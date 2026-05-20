import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class loanfetch extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE", "system", "manager");

            Statement stmt = con.createStatement();
            String q1 = "SELECT * FROM loanapplication";
            ResultSet rs = stmt.executeQuery(q1);

            pw.println("<!DOCTYPE html>");
            pw.println("<html lang='en'>");
            pw.println("<head>");
            pw.println("<meta charset='UTF-8'>");
            pw.println("<title>User Records</title>");
            pw.println("<style>");
            pw.println("body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f9f9f9; padding: 40px; }");
            pw.println("h2 { text-align: center; color: #333; margin-bottom: 30px; }");
            pw.println("table { width: 90%; margin: 0 auto; border-collapse: collapse; background-color: #fff; box-shadow: 0 4px 15px rgba(0,0,0,0.1); border-radius: 10px; overflow: hidden; }");
            pw.println("th, td { padding: 12px 15px; border-bottom: 1px solid #ddd; text-align: left; }");
            pw.println("th { background-color: #007BFF; color: white; text-transform: uppercase; }");
            pw.println("tr:hover { background-color: #f1f1f1; }");
            pw.println("tr:last-child td { border-bottom: none; }");
            pw.println("</style>");
            pw.println("</head>");
            pw.println("<body>");

            pw.println("<h2>Loan Details</h2>");
            pw.println("<table>");
            pw.println("<thead><tr>");
            pw.println("<th>Account Number</th>");
            pw.println("<th>Loan Type</th>");
            pw.println("<th>Loan Amount</th>");
            pw.println("<th>Appliedon</th>");
            pw.println("</tr></thead>");
            pw.println("<tbody>");

            while (rs.next()) {
                pw.println("<tr>");
                pw.println("<td>" + rs.getString("account_number") + "</td>");
                pw.println("<td>" + rs.getString("loantype") + "</td>");
                pw.println("<td>" + rs.getString("loanamount") + "</td>");
                pw.println("<td>" + rs.getString("appliedon") + "</td>");
                pw.println("</tr>");
            }

            pw.println("</tbody></table>");
            pw.println("</body></html>");

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            pw.println("<p style='color:red; text-align:center;'>Error: " + e.getMessage() + "</p>");
        }
    }
}