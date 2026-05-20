import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class transfer extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        String sender = req.getParameter("senderAccountNumber");
        String receiver = req.getParameter("receiverAccountNumber");
        double amount;

        try {
            amount = Double.parseDouble(req.getParameter("transactionAmount"));
        } catch (NumberFormatException e) {
            pw.println("<html><body><h3>Invalid transaction amount. Enter a numeric value.</h3></body></html>");
            return;
        }

        if (sender == null || receiver == null || amount <= 0) {
            pw.println("<html><body><h3>Invalid input. Please try again.</h3></body></html>");
            return;
        }

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "system", "manager");
            con.setAutoCommit(false);

           
            pstmt = con.prepareStatement("SELECT entry_amount FROM RE1 WHERE account_number = ?");
            pstmt.setString(1, sender);
            rs = pstmt.executeQuery();
            if (!rs.next()) {
                pw.println("<html><body><h3>Sender account not found.</h3></body></html>");
                return;
            }
            double senderBalance = rs.getDouble("entry_amount");
            rs.close(); pstmt.close();

            if (senderBalance < amount) {
                pw.println("<html><body><h3>Insufficient funds.</h3></body></html>");
                return;
            }

       
            pstmt = con.prepareStatement("SELECT entry_amount FROM RE1 WHERE account_number = ?");
            pstmt.setString(1, receiver);
            rs = pstmt.executeQuery();
            if (!rs.next()) {
                pw.println("<html><body><h3>Receiver account not found.</h3></body></html>");
                return;
            }
            rs.close(); pstmt.close();

            
            pstmt = con.prepareStatement("UPDATE RE1 SET entry_amount = entry_amount - ? WHERE account_number = ?");
            pstmt.setDouble(1, amount);
            pstmt.setString(2, sender);
            pstmt.executeUpdate();
            pstmt.close();

           
            pstmt = con.prepareStatement("UPDATE RE1 SET entry_amount = entry_amount + ? WHERE account_number = ?");
            pstmt.setDouble(1, amount);
            pstmt.setString(2, receiver);
            pstmt.executeUpdate();
            pstmt.close();

           
            String insertTransactionQuery =
                "INSERT INTO transfer (senders_acc, receiver_acc, amount, transaction_time) VALUES (?, ?, ?, ?)";
            pstmt = con.prepareStatement(insertTransactionQuery);
            pstmt.setString(1, sender);
            pstmt.setString(2, receiver);
            pstmt.setDouble(3, amount);
            pstmt.setTimestamp(4, new java.sql.Timestamp(System.currentTimeMillis()));  // ✅ Use java.sql.Timestamp
            pstmt.executeUpdate();
            pstmt.close();

            con.commit();

            pw.println("<!DOCTYPE html>\n" +
"<html lang=\"en\">\n" +
"<head>\n" +
"    <meta charset=\"UTF-8\">\n" +
"    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
"    <title>Transaction Successful</title>\n" +
"    <link href=\"https://fonts.googleapis.com/css2?family=Nunito+Sans:wght@400;700&display=swap\" rel=\"stylesheet\">\n" +
"    <style>\n" +
"        body {\n" +
"            font-family: 'Nunito Sans', sans-serif;\n" +
"            background-color: #f4f7fc;\n" +
"            margin: 0;\n" +
"            padding: 0;\n" +
"            display: flex;\n" +
"            justify-content: center;\n" +
"            align-items: center;\n" +
"            height: 100vh;\n" +
"        }\n" +
"        .card {\n" +
"            background-color: #fff;\n" +
"            border-radius: 8px;\n" +
"            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);\n" +
"            padding: 40px;\n" +
"            text-align: center;\n" +
"            width: 90%;\n" +
"            max-width: 400px;\n" +
"        }\n" +
"        .icon {\n" +
"            font-size: 50px;\n" +
"            color: #4caf50;\n" +
"            margin-bottom: 20px;\n" +
"        }\n" +
"        h3 {\n" +
"            color: #333;\n" +
"            font-size: 24px;\n" +
"            margin-bottom: 10px;\n" +
"        }\n" +
"        p {\n" +
"            color: #777;\n" +
"            font-size: 16px;\n" +
"            margin-bottom: 20px;\n" +
"        }\n" +
"        a {\n" +
"            background-color: #4caf50;\n" +
"            color: #fff;\n" +
"            text-decoration: none;\n" +
"            padding: 12px 30px;\n" +
"            border-radius: 25px;\n" +
"            font-weight: 700;\n" +
"            transition: background-color 0.3s;\n" +
"        }\n" +
"        a:hover {\n" +
"            background-color: #45a049;\n" +
"        }\n" +
"    </style>\n" +
"</head>\n" +
"<body>\n" +
"    <div class=\"card\">\n" +
"        <div class=\"icon\">✔️</div>\n" +
"        <h3>Transaction Successful!</h3>\n" +
"        <p>Your transaction has been completed successfully.</p>\n" +
"        <a href=\"userlogin.html\">Go to login page</a>\n" +
"    </div>\n" +
"</body>\n" +
"</html>");

        } catch (Exception e) {
            if (con != null) {
                try { con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
            pw.println("<html><body><h3>Error: " + e.getMessage() + "</h3></body></html>");
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}
