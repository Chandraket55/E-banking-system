import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class R1 extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res)
        throws IOException, ServletException {
        
        res.setContentType("text/html");
        PrintWriter pwl = res.getWriter();
        
        String nm = req.getParameter("n1");
        String eid = req.getParameter("n2");
        String pass = req.getParameter("n3");
        String add = req.getParameter("n4");
        String con1 = req.getParameter("n5");
        String sq = req.getParameter("n6");
        String ans = req.getParameter("n7");
        String pan = req.getParameter("n8");
        String ea = req.getParameter("n9");

        try {
              Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:XE", "system", "manager");
            Statement stmt = con.createStatement();

            String q1 = "INSERT INTO RE1 VALUES(account_seq.NEXTVAL, '" + nm + "','" + eid + "','" + pass + "',"
                    + "'" + add + "','" + con1 + "','" + sq + "','" + ans + "','" + pan + "','" + ea + "')";

            int x = stmt.executeUpdate(q1);

            pwl.println("<!DOCTYPE html>");
            pwl.println("<html>");
            pwl.println("<head><title>Registration Status</title>");
            pwl.println("<style>");
            pwl.println("body { font-family: Arial, sans-serif; background-color: #f5f5f5; padding: 40px; }");
            pwl.println(".container { background-color: #fff; padding: 20px; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); max-width: 500px; margin: auto; }");
            pwl.println(".success { color: green; font-size: 18px; margin-bottom: 10px; }");
            pwl.println(".account { font-size: 16px; color: #333; margin-bottom: 20px; }");
            pwl.println(".home-link { display: inline-block; padding: 10px 15px; background-color: #4CAF50; color: white; text-decoration: none; border-radius: 4px; }");
            pwl.println(".home-link:hover { background-color: #45a049; }");
            pwl.println("</style>");
            pwl.println("</head>");
            pwl.println("<body><div class='container'>");

            if (x > 0) {
                ResultSet rs = stmt.executeQuery("SELECT account_seq.CURRVAL FROM dual");
                int accNo = -1;
                if (rs.next()) {
                    accNo = rs.getInt(1);
                }

                pwl.println("<div class='success'>Registration successful &#128512;</div>");
                pwl.println("<div class='account'>Your Account Number is: <strong>" + accNo + "</strong></div>");
                pwl.println("<a class='home-link' href='home2.html'>Go to Home</a>");
            } else {
                pwl.println("<div class='error'>Registration failed. Please try again.</div>");
            }

            pwl.println("</div></body></html>");
            con.close();
        } catch (Exception e) {
            pwl.println("<p style='color:red;'>Error: " + e + "</p>");
        }
    }
}