import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import java.text.SimpleDateFormat;

public class Userfetch extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        // Formatter for neat timestamp output
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE", "system", "manager"
            );
            Statement stmt = con.createStatement();
            String q1 = "SELECT * FROM transfer";
            ResultSet rs = stmt.executeQuery(q1);

            pw.println("<html>");
            pw.println("<head><title>Transaction Records</title>");
            pw.println("<style>");
            pw.println("  body { font-family: Arial, sans-serif; background-color: #f4f6f8; padding: 20px; }");
            pw.println("  table { border-collapse: collapse; width: 90%; margin: 0 auto; "
                    + "box-shadow: 0 2px 10px rgba(0,0,0,0.1); background: #fff; }");
            pw.println("  th, td { border: 1px solid #ddd; padding: 12px 15px; text-align: center; }");
            pw.println("  th { background-color: #007bff; color: white; text-transform: uppercase; }");
            pw.println("  tr:nth-child(even) { background-color: #f9f9f9; }");
            pw.println("  tr:hover { background-color: #d1e7ff; }");
            pw.println("  caption { font-size: 1.5em; margin: 15px 0; font-weight: bold; color: #333; }");
            pw.println("</style></head>");
            pw.println("<body><table>");
            pw.println("<caption>Transaction Records</caption>");
            pw.println("<tr><th>Sender Account No</th><th>Receiver Account No</th>"
                        + "<th>Amount</th><th>Transaction Date & Time</th></tr>");

            while (rs.next()) {
                Timestamp ts = rs.getTimestamp("transaction_time");
                String formattedTime = (ts != null) ? sdf.format(ts) : "N/A";

                pw.println("<tr>");
                pw.println("<td>" + rs.getString("senders_acc") + "</td>");
                pw.println("<td>" + rs.getString("receiver_acc") + "</td>");
                pw.println("<td>" + String.format("%.2f", rs.getDouble("amount")) + "</td>");
                pw.println("<td>" + formattedTime + "</td>");
                pw.println("</tr>");
            }

            pw.println("</table></body></html>");

            rs.close();
            stmt.close();
            con.close();
        } catch (Exception e) {
            pw.println("<html><body><h3>Error: " + e.getMessage() + "</h3></body></html>");
        }
    }
}
