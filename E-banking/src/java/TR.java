import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import java.text.SimpleDateFormat;

public class TR extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        String accountNumber = req.getParameter("accountNumber");

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            pw.println("<html><body><h3>Please provide a valid account number.</h3></body></html>");
            return;
        }

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        // Formatter for neat timestamp output
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "system", "manager");

            String sql = "SELECT senders_acc, receiver_acc, amount, transaction_time " +
                         "FROM transfer " +
                         "WHERE senders_acc = ? OR receiver_acc = ? " +
                         "ORDER BY transaction_time DESC";

            ps = con.prepareStatement(sql);
            ps.setString(1, accountNumber);
            ps.setString(2, accountNumber);
            rs = ps.executeQuery();

            pw.println("<html><head><title>Transaction History</title>");
            pw.println("<style>");
            pw.println("  body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f9f9f9; padding: 30px; }");
            pw.println("  h2 { text-align: center; color: #333; margin-bottom: 30px; }");
            pw.println("  table { border-collapse: collapse; width: 80%; margin: 0 auto; box-shadow: 0 2px 8px rgba(0,0,0,0.1); background: #fff; }");
            pw.println("  th, td { padding: 12px 20px; text-align: center; border-bottom: 1px solid #ddd; }");
            pw.println("  th { background-color: #007bff; color: white; text-transform: uppercase; letter-spacing: 0.05em; }");
            pw.println("  tr:hover { background-color: #f1f7ff; }");
            pw.println("  tr:last-child td { border-bottom: none; }");
            pw.println("  .no-records { text-align: center; padding: 20px; font-style: italic; color: #777; }");
            pw.println("  .back-link { display: block; width: 150px; margin: 30px auto; padding: 12px; text-align: center; background-color: #007bff; color: white; text-decoration: none; border-radius: 5px; font-weight: bold; }");
            pw.println("  .back-link:hover { background-color: #0056b3; }");
            pw.println("</style>");
            pw.println("</head><body>");

            pw.println("<h2>Transaction History for Account: " + accountNumber + "</h2>");
            pw.println("<table>");
            pw.println("<tr><th>Sender Account</th><th>Receiver Account</th><th>Amount</th><th>Time</th></tr>");

            boolean hasRecords = false;
            while (rs.next()) {
                hasRecords = true;
                Timestamp ts = rs.getTimestamp("transaction_time");
                String formattedTime = (ts != null) ? sdf.format(ts) : "N/A";

                pw.println("<tr>");
                pw.printf("<td>%s</td>", rs.getString("senders_acc"));
                pw.printf("<td>%s</td>", rs.getString("receiver_acc"));
                pw.printf("<td>%.2f</td>", rs.getDouble("amount"));
                pw.printf("<td>%s</td>", formattedTime);
                pw.println("</tr>");
            }
            if (!hasRecords) {
                pw.println("<tr><td colspan='4' class='no-records'>No transactions found.</td></tr>");
            }
            pw.println("</table>");
            pw.println("</body></html>");

        } catch (Exception e) {
            pw.println("<html><body><h3>Error: " + e.getMessage() + "</h3></body></html>");
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
