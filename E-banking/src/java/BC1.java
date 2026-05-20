import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class BC1 extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        String password = req.getParameter("password");

        if (password == null || password.isEmpty()) {
            pw.println("<html><body><h3>Please provide a password</h3></body></html>");
            return;
        }

        try {

            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "system", "manager");

            String query = "SELECT entry_amount FROM RE1 WHERE password = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, password);

            ResultSet rs = pstmt.executeQuery();

            if (!rs.next()) {
                pw.println("<html><body><h3>No user found with password: " + password + "</h3></body></html>");
            } else {

                double balance = rs.getDouble("entry_amount");
                pw.println("<html>\n" +
                            "<body>\n" +
                            "    <style>\n" +
                            "        table {\n" +
                            "            width: 50%;\n" +
                            "            margin: 50px auto;\n" +
                            "            border-collapse: collapse;\n" +
                            "            border-radius: 10px;\n" +
                            "            overflow: hidden;\n" +
                            "            box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.1);\n" +
                            "        }\n" +
                            "        th, td {\n" +
                            "            padding: 15px;\n" +
                            "            text-align: center;\n" +
                            "            border: 1px solid #ddd;\n" +
                            "        }\n" +
                            "        th {\n" +
                            "            background-color: #4CAF50;\n" +
                            "            color: white;\n" +
                            "            font-size: 18px;\n" +
                            "        }\n" +
                            "        td {\n" +
                            "            background-color: #f9f9f9;\n" +
                            "            font-size: 16px;\n" +
                            "        }\n" +
                            "        tr:hover {\n" +
                            "            background-color: #D6EEEE;\n" +
                            "        }\n" +
                            "        .container {\n" +
                            "            text-align: center;\n" +
                            "            margin-top: 50px;\n" +
                            "        }\n" +
                            "        h2 {\n" +
                            "            color: #333;\n" +
                            "            font-size: 24px;\n" +
                            "        }\n" +
                            "    </style>\n" +
                            "\n" +
                            "    <div class=\"container\">\n" +
                            "        <h2>Your Account Balance</h2>\n" +
                            "        <table>\n" +
                            "            <tr>\n" +
                            "                <th>Balance</th>\n" +
                            "            </tr>\n" +
                            "            <tr>\n" +
                            "                <td>Rs " + balance + "</td>\n" + 
                            "            </tr>\n" +
                            "        </table>\n" +
                            "    </div>\n" +
                            "</body>\n" +
                            "</html>");
            }
            con.close();
        } catch (Exception e) {
            pw.println("<html><body><h3>Error: " + e.getMessage() + "</h3></body></html>");
        }
    }
}