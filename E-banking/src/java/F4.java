import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
public class F4 extends HttpServlet
{
    public void doPost(HttpServletRequest req,
            HttpServletResponse res) throws IOException,
    ServletException
    {
        res.setContentType("text/html");
        PrintWriter pwl=res.getWriter();
        
        String npass=req.getParameter("password");
        String eid;
           
       try
       {
           HttpSession ses=req.getSession();
        eid=(String)ses.getAttribute("email");
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con=DriverManager.getConnection ("jdbc:oracle:thin:@localhost:1521:XE","system","manager");
            Statement stmt=con.createStatement();
            
            String q1="Update RE1 set password='"+npass+"' where email='"+eid+"'";
            int x=stmt.executeUpdate(q1);
          
            if (x>0)
            {
                
                pwl.println("<!DOCTYPE html>\n" +
"<html>\n" +
"<head>\n" +
"    <title>Password Updated</title>\n" +
"    <style>\n" +
"        body {\n" +
"            font-family: Arial, sans-serif;\n" +
"            background-color: #f2f2f2;\n" +
"            text-align: center;\n" +
"            padding-top: 100px;\n" +
"        }\n" +
"\n" +
"        .message {\n" +
"            background-color: #ffffff;\n" +
"            border: 1px solid #ccc;\n" +
"            padding: 20px;\n" +
"            display: inline-block;\n" +
"            border-radius: 4px;\n" +
"        }\n" +
"\n" +
"        a {\n" +
"            display: inline-block;\n" +
"            margin-top: 15px;\n" +
"            text-decoration: none;\n" +
"            color: white;\n" +
"            background-color: #007BFF;\n" +
"            padding: 8px 16px;\n" +
"            border-radius: 4px;\n" +
"        }\n" +
"\n" +
"        a:hover {\n" +
"            background-color: #0056b3;\n" +
"        }\n" +
"    </style>\n" +
"</head>\n" +
"<body>\n" +
"    <div class=\"message\">\n" +
"        <p><strong>Password updated successfully &#128522 </strong></p>\n" +
"        <a href=\"userlogin.html\">Go to Login Page</a>\n" +
"    </div>\n" +
"</body>\n" +
"</html>");
            }
            else
            {
                pwl.println("Failure");
            }
             con.close();
       }
       catch (Exception e){
            pwl.println(e);
        }
    }
}