import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
public class user1 extends HttpServlet
{
    public void doPost(HttpServletRequest req,
            HttpServletResponse res) throws IOException,
    ServletException
    {
        res.setContentType("text/html");
        PrintWriter pwl=res.getWriter();
         String eid=req.getParameter("L1");
          String pass=req.getParameter("L2");
          String pan=req.getParameter("L3");
         
       try
       {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con=DriverManager.getConnection ("jdbc:oracle:thin:@localhost:1521:XE","system","manager");
            Statement stmt=con.createStatement();
            
            String q1="select * from RE1 where email='"+eid+"' and password='"+pass+"' and Pan='"+pan+"'";
             ResultSet rs= stmt.executeQuery(q1);
            if (rs.next())
            {
                
            pwl.println("<!DOCTYPE html>\n" +
"<html lang=\"en\">\n" +
"<head>\n" +
"    <meta charset=\"UTF-8\">\n" +
"    <title>E-Banking Dashboard</title>\n" +
"    <style>\n" +
"        body {\n" +
"            font-family: Arial, sans-serif;\n" +
"            background-color: #f2f2f2;\n" +
"            margin: 0;\n" +
"            padding: 0;\n" +
"        }\n" +
"\n" +
"        .header {\n" +
"            background-color: #2c3e50;\n" +
"            color: white;\n" +
"            padding: 15px;\n" +
"            text-align: center;\n" +
"        }\n" +
"\n" +
"        .container {\n" +
"            padding: 20px;\n" +
"        }\n" +
"\n" +
"        .section {\n" +
"            background-color: #ffffff;\n" +
"            padding: 15px;\n" +
"            margin-bottom: 15px;\n" +
"            border: 1px solid #ccc;\n" +
"        }\n" +
"\n" +
"        a {\n" +
"            display: inline-block;\n" +
"            background-color: #007BFF;\n" +
"            color: white;\n" +
"            padding: 8px 15px;\n" +
"            margin-right: 10px;\n" +
"            border-radius: 4px;\n" +
"            text-decoration: none;\n" +
"            font-weight: bold;\n" +
"            transition: background-color 0.3s ease;\n" +
"        }\n" +
"\n" +
"        a:hover {\n" +
"            background-color: #0056b3;\n" +
"            text-decoration: none;\n" +
"        }\n" +
"\n" +
"        .logout {\n" +
"            text-align: right;\n" +
"            margin-top: -40px;\n" +
"            margin-right: 15px;\n" +
"        }\n" +
"\n" +
"        .logout a {\n" +
"            background-color: #d9534f;\n" +
"            color: white;\n" +
"            padding: 5px 10px;\n" +
"            border-radius: 3px;\n" +
"        }\n" +
"\n" +
"        .logout a:hover {\n" +
"            background-color: #c9302c;\n" +
"        }\n" +
"    </style>\n" +
"</head>\n" +
"<body>\n" +
"\n" +
"    <div class=\"header\">\n" +
"        <h2>E-Banking</h2>\n" +
"        <div class=\"logout\">\n" +
"            <a href=\"Home.html\">Logout</a>\n" +
"        </div>\n" +
"    </div>\n" +
"\n" +
"    <div class=\"container\">\n" +
"\n" +
"        <div class=\"section\">\n" +
"            <h3>DASHBOARD</h3>\n" +
"            <a href=\"Trans.html\">Transfer</a>\n" +
"            <a href=\"History.html\">Transactions</a>\n" +
"            <a href=\"BC.html\">Check Balance</a>\n" +
"            <a href=\"profile.html\">Profile</a>\n" +
"        </div>\n" +
"\n" +
"    </div>\n" +
"\n" +
"</body>\n" +
"</html>\n" );

            }
            else
            {
                pwl.println("Your Email Id or Password is Wrong");
            }
             con.close();
       }
       catch (Exception e){
            pwl.println(e);
        }
    }
}