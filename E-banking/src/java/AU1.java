import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class AU1 extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        int userCount = 0;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:XE", "system", "manager");

            String query = "SELECT COUNT(*) FROM RE1";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                userCount = rs.getInt(1);
            }
            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
            return; 
        }
        out.println("<html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8' />");
        out.println("<title>Total Users</title>");
        out.println("<style>");
        out.println("body {");
        out.println("font-family: Arial, sans-serif;");
        out.println("background-color: #f9f9f9;");
        out.println("padding: 40px;");
        out.println("display: flex;");
        out.println("justify-content: center;");
        out.println("align-items: center;");
        out.println("height: 100vh;");
        out.println(" }");
        out.println(".container {");
        out.println("background: #fff;");
        out.println("padding: 30px 50px;");
        out.println("border-radius: 10px;");
        out.println("box-shadow: 0 4px 15px rgba(0,0,0,0.1);");
        out.println("text-align: center;");
        out.println("max-width: 400px;");
        out.println(" }");
        out.println("h2 {");
        out.println("color: #333;");
        out.println(" margin-bottom: 20px;");
        out.println(" }");
        out.println(".count {");
        out.println("font-size: 48px;");
        out.println("font-weight: bold;");
        out.println("color: #007BFF;");
        out.println("        }");
        out.println("    </style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h2>Total Users</h2>");
        out.println("<div class='count'>" + userCount + "</div>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}