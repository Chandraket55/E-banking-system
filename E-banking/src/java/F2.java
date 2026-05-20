import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.*;
import javax.servlet.http.*;

public class F2 extends HttpServlet
{
    public void doPost(HttpServletRequest req,
            HttpServletResponse res) throws IOException,
    ServletException
    {
        res.setContentType("text/html");
        PrintWriter pwl=res.getWriter();
        String eid=req.getParameter("n1");
        
        try
       {
           HttpSession ses=req.getSession();
           ses.setAttribute("email",eid);
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con=DriverManager.getConnection ("jdbc:oracle:thin:@localhost:1521:XE","system","manager");
            Statement stmt=con.createStatement();
            
            String q1="select * from RE1 where email='"+eid+"'";
             ResultSet rs= stmt.executeQuery(q1);
            if (rs.next())
            {
                
                pwl.println("<!DOCTYPE html>\n" +
"<html lang=\"en\">\n" +
"<head>\n" +
"    <meta charset=\"UTF-8\">\n" +
"    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
"    <title>Security Question</title>\n" +
"    <style>\n" +
"        body {\n" +
"            font-family: Arial, sans-serif;\n" +
"            background-color: #f2f2f2;\n" +
"            padding: 40px;\n" +
"        }\n" +
"\n" +
"        form {\n" +
"            background-color: #fff;\n" +
"            padding: 20px 30px;\n" +
"            max-width: 400px;\n" +
"            margin: auto;\n" +
"            border: 1px solid #ccc;\n" +
"            border-radius: 6px;\n" +
"        }\n" +
"\n" +
"        h3 {\n" +
"            color: #333;\n" +
"        }\n" +
"\n" +
"        label {\n" +
"            display: block;\n" +
"            margin-top: 15px;\n" +
"            margin-bottom: 5px;\n" +
"            font-weight: bold;\n" +
"        }\n" +
"\n" +
"        input[type=\"text\"] {\n" +
"            width: 100%;\n" +
"            padding: 8px;\n" +
"            border-radius: 4px;\n" +
"            border: 1px solid #ccc;\n" +
"        }\n" +
"\n" +
"        input[type=\"submit\"] {\n" +
"            margin-top: 20px;\n" +
"            padding: 10px 15px;\n" +
"            border: none;\n" +
"            background-color: #007BFF;\n" +
"            color: white;\n" +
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
"    <form method=\"post\" action=\"F3\">\n" +
"        <h3>\n" +
"            Security question: \n" +
"           \n" +
"            Your birthplace or nick name which one you choose?\n" +
"        </h3>\n" +
"\n" +
"        <label for=\"answer\">Answer:</label>\n" +
"        <input type=\"text\" name=\"answer\" id=\"answer\">\n" +
"\n" +
"        <input type=\"submit\" value=\"Submit\">\n" +
"    </form>\n" +
"</body>\n" +
"</html>");
            }
            else
            {
                pwl.println("Faliure");
            }
             con.close();
       }
       catch (Exception e){
            pwl.println(e);
        }
    }
}