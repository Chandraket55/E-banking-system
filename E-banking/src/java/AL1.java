import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class AL1 extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        res.setContentType("text/html");
        PrintWriter pwl = res.getWriter();
        String eid = req.getParameter("L1");
        String pass = req.getParameter("L2");

        if (eid == null || pass == null || eid.trim().isEmpty() || pass.trim().isEmpty()) {
            pwl.println("<h3>Email and Password cannot be empty.</h3>");
            return;
        }

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:XE", "system", "manager");

            String q1 = "SELECT * FROM manager WHERE email = ? AND password = ?";
            PreparedStatement ps = con.prepareStatement(q1);
            ps.setString(1, eid.trim());
            ps.setString(2, pass.trim());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                pwl.println("<!DOCTYPE html>\n" +
                    "<html lang=\"en\">\n" +
                    "<head>\n" +
                    "    <meta charset=\"UTF-8\" />\n" +
                    "    <title>Admin Panel</title>\n" +
                    "    <style>\n" +
                    "        body {\n" +
                    "            font-family: Arial, sans-serif;\n" +
                    "            background-color: #f9f9f9;\n" +
                    "            padding: 40px;\n" +
                    "            display: flex;\n" +
                    "            flex-direction: column;\n" +
                    "            align-items: center;\n" +
                    "            height: 100vh;\n" +
                    "            margin: 0;\n" +
                    "        }\n" +
                    "        h1 {\n" +
                    "            color: #333;\n" +
                    "            margin-bottom: 40px;\n" +
                    "        }\n" +
                    "        .dashboard {\n" +
                    "            display: flex;\n" +
                    "            gap: 30px;\n" +
                    "            flex-wrap: wrap;\n" +
                    "            justify-content: center;\n" +
                    "        }\n" +
                    "        .panel {\n" +
                    "            background: #fff;\n" +
                    "            padding: 30px 40px;\n" +
                    "            border-radius: 10px;\n" +
                    "            box-shadow: 0 4px 15px rgba(0,0,0,0.1);\n" +
                    "            text-align: center;\n" +
                    "            width: 300px;\n" +
                    "        }\n" +
                    "        h2 {\n" +
                    "            color: #333;\n" +
                    "            margin-bottom: 20px;\n" +
                    "        }\n" +
                    "        .count {\n" +
                    "            font-size: 48px;\n" +
                    "            font-weight: bold;\n" +
                    "            color: #007BFF;\n" +
                    "            margin-top: 20px;\n" +
                    "        }\n" +
                    "        .btn {\n" +
                    "            padding: 10px 20px;\n" +
                    "            background-color: #007BFF;\n" +
                    "            color: white;\n" +
                    "            border: none;\n" +
                    "            border-radius: 6px;\n" +
                    "            cursor: pointer;\n" +
                    "            font-size: 16px;\n" +
                    "            margin-top: 15px;\n" +
                    "        }\n" +
                    "        .btn:hover {\n" +
                    "            background-color: #0056b3;\n" +
                    "        }\n" +
                    "    </style>\n" +
                    "</head>\n" +
                    "<body>\n" +
                    "    <h1>Manager Panel</h1>\n" +
                    "    <div class=\"dashboard\">\n" +
                          
                    "        <!-- Active User Information Panel -->\n" +
                    "        <div class=\"panel\">\n" +
                    "            <h2>User Information</h2>\n" +
                    "            <form action=\"Afetch\" method=\"post\">\n" +
                    "                <button type=\"submit\" class=\"btn\">View Users</button>\n" +
                    "            </form>\n" +
                    "        </div>\n" +
                    "        <!-- Transactions Panel -->\n" +
                    "        <div class=\"panel\">\n" +
                    "            <h2>Transactions</h2>\n" +
                    "            <form action=\"Userfetch\" method=\"post\">\n" +
                    "                <button type=\"submit\" class=\"btn\">View Transactions</button>\n" +
                    "            </form>\n" +
                    "        </div>\n" +
                    "        <!-- Loan Details Panel -->\n" +
                    "        <div class=\"panel\">\n" +
                    "            <h2>Loan Details</h2>\n" +
                    "            <form action=\"loanfetch\" method=\"post\">\n" +
                    "                <button type=\"submit\" class=\"btn\">View Loan Details</button>\n" +
                    "            </form>\n" +
                    "        </div>\n" +
                    "    </div>\n" +
                    "</body>\n" +
                    "</html>");
            } else {
                pwl.println("<h3 style='color:red;'>Your Email or Password is incorrect.</h3>");
            }

            con.close();
        } catch (Exception e) {
            pwl.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
