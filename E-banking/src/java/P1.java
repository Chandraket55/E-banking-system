import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class P1 extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        String email = req.getParameter("email"); // Get email from form input

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE", "system", "manager");

            String q = "SELECT * FROM RE1 WHERE email = ?";
            PreparedStatement pst = con.prepareStatement(q);
            pst.setString(1, email);

            ResultSet rs = pst.executeQuery();

            pw.println("<html>");
            pw.println("<head>");
            pw.println("<style>");
            pw.println("body { font-family: Arial, sans-serif; background-color: #f4f4f4; padding: 40px; text-align: center; }");
            pw.println("h2 { color: #333; }");
            pw.println("table { margin: 0 auto; border-collapse: collapse; width: 80%; background-color: #fff; }");
            pw.println("th, td { border: 1px solid #ccc; padding: 10px; text-align: left; }");
            pw.println("th { background-color: #007BFF; color: white; }");
            pw.println("tr:hover { background-color: #f1f1f1; }");
            pw.println("</style>");
            pw.println("</head>");
            pw.println("<body>");

            pw.println("<h2>User Details</h2>");
            pw.println("<table>");
            pw.println("<tr><th>ACCOUNT NUMBER</th><th>Email</th><th>Password</th><th>Name</th><th>Address</th><th>Contact</th><th>PAN</th></tr>");

            if (rs.next()) {
                pw.println("<tr>");
                pw.println("<td>" + rs.getString("account_number") + "</td>");
                pw.println("<td>" + rs.getString("email") + "</td>");
                pw.println("<td>" + rs.getString("password") + "</td>");
                pw.println("<td>" + rs.getString("name") + "</td>");
                pw.println("<td>" + rs.getString("address") + "</td>");
                pw.println("<td>" + rs.getString("contact") + "</td>");
                pw.println("<td>" + rs.getString("pan") + "</td>");
                pw.println("</tr>");
            } else {
                pw.println("<tr><td colspan='5'>No details found for the entered email.</td></tr>");
            }
         

            pw.println("</table>");
            pw.println("</body></html>");

            con.close();
        } catch (Exception e) {
            pw.println("<p>Error: " + e.getMessage() + "</p>");
        }
    }
}