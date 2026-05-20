import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
public class F3 extends HttpServlet
{
    public void doPost(HttpServletRequest req,
            HttpServletResponse res) throws IOException,
    ServletException
    {
        res.setContentType("text/html");
        PrintWriter pwl=res.getWriter();
        String eid;
        String ans=req.getParameter("answer");
        
            
               
            
            
       try
       {
           HttpSession ses=req.getSession();
        eid=(String)ses.getAttribute("email");
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con=DriverManager.getConnection ("jdbc:oracle:thin:@localhost:1521:XE","system","manager");
            Statement stmt=con.createStatement();
            
            String q1="select * from RE1 where email='"+eid+"' and answer='"+ans+"'";
            ResultSet rs=stmt.executeQuery(q1);
          
            if (rs.next())
            {
                
                pwl.println("<!DOCTYPE html>\n" +
"<html lang=\"en\">\n" +
"<head>\n" +
"    <meta charset=\"UTF-8\">\n" +
"    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
"    <title>Set New Password</title>\n" +
"    <style>\n" +
"        body {\n" +
"            font-family: Arial, sans-serif;\n" +
"            background-color: #f5f5f5;\n" +
"            padding: 50px;\n" +
"        }\n" +
"\n" +
"        form {\n" +
"            background-color: #ffffff;\n" +
"            padding: 20px 25px;\n" +
"            max-width: 350px;\n" +
"            margin: auto;\n" +
"            border: 1px solid #ddd;\n" +
"            border-radius: 5px;\n" +
"        }\n" +
"\n" +
"        label {\n" +
"            font-weight: bold;\n" +
"            margin-bottom: 6px;\n" +
"            display: block;\n" +
"        }\n" +
"\n" +
"        input[type=\"text\"] {\n" +
"            width: 100%;\n" +
"            padding: 8px;\n" +
"            margin-top: 5px;\n" +
"            margin-bottom: 15px;\n" +
"            border: 1px solid #ccc;\n" +
"            border-radius: 4px;\n" +
"        }\n" +
"\n" +
"        input[type=\"submit\"] {\n" +
"            width: 100%;\n" +
"            padding: 10px;\n" +
"            background-color: #007BFF;\n" +
"            border: none;\n" +
"            color: white;\n" +
"            font-weight: bold;\n" +
"            border-radius: 4px;\n" +
"            cursor: pointer;\n" +
"        }\n" +
"\n" +
"        input[type=\"submit\"]:hover {\n" +
"            background-color: #0056b3;\n" +
"        }\n" +
"    </style>\n" +
"</head>\n" +
"<body>\n" +
"    <form method=\"post\" action=\"F4\">\n" +
"        <label for=\"password\">New Password:</label>\n" +
"        <input type=\"text\" name=\"password\" id=\"password\" placeholder=\"Enter new password\">\n" +
"\n" +
"        <input type=\"submit\" value=\"Submit\">\n" +
"    </form>\n" +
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