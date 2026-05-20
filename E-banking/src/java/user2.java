import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
public class user2 extends HttpServlet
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
"    <meta charset=\"UTF-8\" />\n" +
"    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\" />\n" +
"    <title>E-Banking Dashboard</title>\n" +
"    <!-- Google Fonts -->\n" +
"    <link href=\"https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap\" rel=\"stylesheet\" />\n" +
"    <link href=\"https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap\" rel=\"stylesheet\">\n" +
"    <!-- Font Awesome for Icons -->\n" +
"    <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css\" />\n" +
"    <style>\n" +
"        /* --- Root Variables --- */\n" +
"        :root {\n" +
"            --primary-color: #0077b6;\n" +
"            --secondary-color: #00b4d8;\n" +
"            --header-bg-start: #2c3e50;\n" +
"            --header-bg-end: #34495e;\n" +
"            --dashboard-bg: #f4f7fa;\n" +
"            --card-bg: #ffffff;\n" +
"            --text-color: #34495e;\n" +
"            --text-light: #718096;\n" +
"            --danger-color: #e74c3c;\n" +
"            --border-color: #e1e8ed;\n" +
"            --shadow: 0 4px 15px rgba(0, 0, 0, 0.07);\n" +
"            --hover-shadow: 0 8px 25px rgba(0, 0, 0, 0.1);\n" +
"        }\n" +
"\n" +
"        /* --- General Styling --- */\n" +
"        * {\n" +
"            margin: 0;\n" +
"            padding: 0;\n" +
"            box-sizing: border-box;\n" +
"        }\n" +
"\n" +
"        body {\n" +
"            font-family: \"Poppins\", sans-serif;\n" +
"            background-color: var(--dashboard-bg);\n" +
"            color: var(--text-color);\n" +
"            line-height: 1.6;\n" +
"        }\n" +
"\n" +
"        /* --- Header Styling --- */\n" +
"        .header {\n" +
"            background: linear-gradient(90deg, var(--header-bg-start), var(--header-bg-end));\n" +
"            color: white;\n" +
"            padding: 20px 40px;\n" +
"            display: flex;\n" +
"            justify-content: space-between;\n" +
"            align-items: center;\n" +
"            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);\n" +
"        }\n" +
"\n" +
"        .header h2 {\n" +
"            font-size: 1.8em;\n" +
"            font-weight: 600;\n" +
"        }\n" +
"\n" +
"        .header h2 i {\n" +
"            margin-right: 12px;\n" +
"        }\n" +
"\n" +
"        /* --- Logout Button Styling --- */\n" +
"        .logout-btn {\n" +
"            display: flex;\n" +
"            align-items: center;\n" +
"            background: transparent;\n" +
"            border: 2px solid var(--danger-color);\n" +
"            color: var(--danger-color);\n" +
"            padding: 8px 18px;\n" +
"            border-radius: 25px;\n" +
"            text-decoration: none;\n" +
"            transition: all 0.3s ease;\n" +
"            font-weight: 600;\n" +
"        }\n" +
"\n" +
"        .logout-btn i {\n" +
"            margin-right: 8px;\n" +
"        }\n" +
"\n" +
"        .logout-btn:hover {\n" +
"            background-color: var(--danger-color);\n" +
"            color: var(--card-bg);\n" +
"            transform: translateY(-2px);\n" +
"            box-shadow: 0 4px 10px rgba(231, 76, 60, 0.4);\n" +
"        }\n" +
"\n" +
"        /* --- Main Container --- */\n" +
"        .container {\n" +
"            padding: 40px;\n" +
"            max-width: 1200px;\n" +
"            margin: auto;\n" +
"        }\n" +
"\n" +
"        /* --- Universal Section Styling --- */\n" +
"        .content-section {\n" +
"            display: none; /* All sections hidden by default */\n" +
"        }\n" +
"        .content-section.active {\n" +
"            display: block; /* Active section is shown */\n" +
"        }\n" +
"\n" +
"        /* --- DASHBOARD SECTION STYLES --- */\n" +
"        .dashboard-card {\n" +
"            background-color: var(--card-bg);\n" +
"            border-radius: 15px;\n" +
"            box-shadow: var(--shadow);\n" +
"            padding: 40px;\n" +
"            border: 1px solid var(--border-color);\n" +
"        }\n" +
"\n" +
"        .card-header h3 {\n" +
"            font-size: 1.6em;\n" +
"            margin-bottom: 30px;\n" +
"            padding-bottom: 20px;\n" +
"            border-bottom: 2px solid var(--border-color);\n" +
"            color: var(--primary-color);\n" +
"            text-align: center;\n" +
"        }\n" +
"\n" +
"        .actions-grid {\n" +
"            display: grid;\n" +
"            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));\n" +
"            gap: 30px;\n" +
"        }\n" +
"\n" +
"        .action-card {\n" +
"            background: linear-gradient(145deg, #f9f9f9, #e6e6e6);\n" +
"            padding: 30px;\n" +
"            text-align: center;\n" +
"            border-radius: 15px;\n" +
"            border: 1px solid var(--border-color);\n" +
"            box-shadow: var(--shadow);\n" +
"            text-decoration: none;\n" +
"            color: var(--text-color);\n" +
"            position: relative;\n" +
"            overflow: hidden;\n" +
"            transition: transform 0.3s ease, box-shadow 0.3s ease;\n" +
"            cursor: pointer;\n" +
"        }\n" +
"\n" +
"        .action-card:hover {\n" +
"            transform: translateY(-8px);\n" +
"            box-shadow: var(--hover-shadow);\n" +
"            color: var(--primary-color);\n" +
"        }\n" +
"\n" +
"        .action-card i {\n" +
"            font-size: 3em;\n" +
"            margin-bottom: 20px;\n" +
"            color: var(--primary-color);\n" +
"            transition: transform 0.3s ease;\n" +
"        }\n" +
"        \n" +
"        .action-card:hover i {\n" +
"            transform: scale(1.1);\n" +
"        }\n" +
"\n" +
"        .action-card p {\n" +
"            font-weight: 600;\n" +
"            font-size: 1.1em;\n" +
"        }\n" +
"\n" +
"        /* --- LOAN & KYC FORM CONTAINER SHARED STYLES --- */\n" +
"        .form-container {\n" +
"            background-color: #ffffff;\n" +
"            padding: 40px;\n" +
"            border-radius: 12px;\n" +
"            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);\n" +
"            width: 100%;\n" +
"            max-width: 700px; /* Standardize max-width */\n" +
"            margin: auto;\n" +
"            animation: fadeIn 0.8s ease-out;\n" +
"        }\n" +
"\n" +
"        @keyframes fadeIn {\n" +
"            from { opacity: 0; transform: translateY(20px); }\n" +
"            to { opacity: 1; transform: translateY(0); }\n" +
"        }\n" +
"\n" +
"        .form-container h2 {\n" +
"            font-family: 'Poppins', sans-serif;\n" +
"            color: #2c3e50;\n" +
"            margin-bottom: 30px;\n" +
"            font-size: 2.2em;\n" +
"            text-align: center;\n" +
"            font-weight: 700;\n" +
"            position: relative;\n" +
"        }\n" +
"\n" +
"        .form-container h2::after {\n" +
"            content: '';\n" +
"            display: block;\n" +
"            width: 60px;\n" +
"            height: 4px;\n" +
"            background-color: #007bff;\n" +
"            margin: 10px auto 0;\n" +
"            border-radius: 2px;\n" +
"        }\n" +
"\n" +
"        .back-btn {\n" +
"            background-color: #6c757d;\n" +
"            color: white;\n" +
"            padding: 15px 25px;\n" +
"            border: none;\n" +
"            border-radius: 8px;\n" +
"            cursor: pointer;\n" +
"            font-size: 1.1em;\n" +
"            font-weight: 700;\n" +
"            margin-top: 10px;\n" +
"            transition: background-color 0.3s ease, transform 0.2s ease;\n" +
"            box-shadow: 0 4px 10px rgba(108, 117, 125, 0.3);\n" +
"            text-align: center;\n" +
"        }\n" +
"\n" +
"        .back-btn:hover {\n" +
"             background-color: #5a6268;\n" +
"             transform: translateY(-2px);\n" +
"        }\n" +
"\n" +
"        /* --- LOAN APPLICATION SPECIFIC STYLES --- */\n" +
"        #loan-section form {\n" +
"            display: flex;\n" +
"            flex-direction: column;\n" +
"            gap: 20px;\n" +
"            text-align: left;\n" +
"        }\n" +
"\n" +
"        #loan-section input[type=\"text\"],\n" +
"        #loan-section input[type=\"number\"],\n" +
"        #loan-section select {\n" +
"            width: 100%; padding: 12px 15px; border: 1px solid #ced4da;\n" +
"            border-radius: 8px; font-size: 1em; font-family: 'Roboto', sans-serif;\n" +
"            transition: border-color 0.3s ease, box-shadow 0.3s ease; appearance: none;\n" +
"            background-color: #f8f9fa;\n" +
"        }\n" +
"\n" +
"        #loan-section select {\n" +
"            background-image: url('data:image/svg+xml;utf8,<svg fill=\"%23444\" height=\"24\" viewBox=\"0 0 24 24\" width=\"24\" xmlns=\"http://www.w3.org/2000/svg\"><path d=\"M7 10l5 5 5-5z\"/></svg>');\n" +
"            background-repeat: no-repeat;\n" +
"            background-position: right 15px center;\n" +
"            background-size: 18px;\n" +
"            padding-right: 40px;\n" +
"        }\n" +
"\n" +
"        #loan-section input[type=\"submit\"] {\n" +
"            background-color: #007bff; color: white; padding: 15px 25px; border: none;\n" +
"            border-radius: 8px; cursor: pointer; font-size: 1.2em; font-weight: 700;\n" +
"            margin-top: 10px; transition: background-color 0.3s ease, transform 0.2s ease;\n" +
"            box-shadow: 0 4px 10px rgba(0, 123, 255, 0.3);\n" +
"        }\n" +
"         #loan-section input[type=\"submit\"]:hover {\n" +
"             background-color: #0056b3;\n" +
"             transform: translateY(-2px);\n" +
"         }\n" +
"\n" +
"        /* --- KYC SECTION SPECIFIC STYLES --- */\n" +
"        .kyc-header { text-align: center; margin-bottom: 35px; }\n" +
"        .kyc-header i { font-size: 3em; color: var(--primary-color); margin-bottom: 10px; }\n" +
"        .kyc-header p { color: var(--text-light); font-size: 1.1em; }\n" +
"        .form-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 25px; }\n" +
"        .form-group { display: flex; flex-direction: column; }\n" +
"        .form-group label { font-weight: 500; margin-bottom: 8px; font-size: 0.95em; }\n" +
"        .form-group input { width: 100%; padding: 12px; border: 1px solid var(--border-color); border-radius: 8px; font-size: 1em; }\n" +
"        .file-upload-group { border: 2px dashed var(--border-color); border-radius: 12px; padding: 20px; text-align: center; cursor: pointer; }\n" +
"        .file-upload-group input[type=\"file\"] { display: none; }\n" +
"        .file-upload-group i { font-size: 2.5em; color: var(--text-light); margin-bottom: 10px; }\n" +
"        .file-name { font-size: 0.9em; color: #2f855a; margin-top: 8px; font-weight: 600; }\n" +
"        .submit-btn { background-color: var(--primary-color); color: white; padding: 15px; border: none; border-radius: 8px; cursor: pointer; font-size: 1.1em; width: 100%; margin-top: 25px; display: flex; align-items: center; justify-content: center; gap: 10px; }\n" +
"        .submit-btn:hover { background-color: #004552; transform: translateY(-3px); }\n" +
"\n" +
"    </style>\n" +
"</head>\n" +
"<body>\n" +
"\n" +
"    <header class=\"header\">\n" +
"        <h2><i class=\"fas fa-university\"></i>TrustWell Bank</h2>\n" +
"        <a href=\"Home.html\" class=\"logout-btn\">\n" +
"            <i class=\"fas fa-sign-out-alt\"></i>Logout\n" +
"        </a>\n" +
"    </header>\n" +
"\n" +
"    <div class=\"container\">\n" +
"        <!-- Main Dashboard Section -->\n" +
"        <div id=\"dashboard-section\" class=\"content-section active\">\n" +
"            <div class=\"dashboard-card\">\n" +
"                <div class=\"card-header\">\n" +
"                    <h3>DASHBOARD</h3>\n" +
"                </div>\n" +
"                <div class=\"actions-grid\">\n" +
"                    <a href=\"Trans.html\" class=\"action-card\"><i class=\"fas fa-exchange-alt\"></i><p>Transfer</p></a>\n" +
"                    <a href=\"History.html\" class=\"action-card\"><i class=\"fas fa-history\"></i><p>Transactions</p></a>\n" +
"                    <a href=\"BC.html\" class=\"action-card\"><i class=\"fas fa-wallet\"></i><p>Check Balance</p></a>\n" +
"                    <a href=\"profile.html\" class=\"action-card\"><i class=\"fas fa-user-circle\"></i><p>Profile</p></a>\n" +
"                    <a id=\"show-loan-form\" class=\"action-card\"><i class=\"fas fa-hand-holding-usd\"></i><p>Apply for Loan</p></a>\n" +
"                    <a id=\"show-kyc-form\" class=\"action-card\"><i class=\"fas fa-user-check\"></i><p>Update KYC</p></a>\n" +
"                </div>\n" +
"            </div>\n" +
"        </div>\n" +
"\n" +
"        <!-- Loan Application Section -->\n" +
"        <div id=\"loan-section\" class=\"content-section\">\n" +
"            <div class=\"form-container\">\n" +
"                <h2>Apply for Loan</h2>\n" +
"                <form action=\"loanservlet\" method=\"post\">\n" +
"                    <div class=\"form-group\"><label for=\"account_no\">Account No:</label><input type=\"text\" id=\"account_no\" name=\"account_no\" required></div>\n" +
"                    <div class=\"form-group\"><label for=\"loan_type\">Loan Type:</label>\n" +
"                        <select id=\"loan_type\" name=\"loan_type\">\n" +
"                            <option value=\"Home Loan\">Home Loan</option>\n" +
"                            <option value=\"Personal Loan\">Personal Loan</option>\n" +
"                            <option value=\"Education Loan\">Education Loan</option>\n" +
"                        </select>\n" +
"                    </div>\n" +
"                    <div class=\"form-group\"><label for=\"loan_amount\">Loan Amount:</label><input type=\"number\" id=\"loan_amount\" name=\"loan_amount\" required min=\"1000\"></div>\n" +
"                    <input type=\"submit\" value=\"Apply Loan\">\n" +
"                    <button type=\"button\" class=\"back-btn\">Back to Dashboard</button>\n" +
"                </form>\n" +
"            </div>\n" +
"        </div>\n" +
"\n" +
"        <!-- KYC Section -->\n" +
"        <div id=\"kyc-section\" class=\"content-section\">\n" +
"            <div class=\"form-container\">\n" +
"                <div class=\"kyc-header\">\n" +
"                    <i class=\"fas fa-user-check\"></i>\n" +
"                    <h2>KYC Verification</h2>\n" +
"                    <p>Update your information to keep your account secure.</p>\n" +
"                </div>\n" +
"                <form action=\"#\" method=\"post\">\n" +
"                    <div class=\"form-grid\">\n" +
"                        <div class=\"form-group\"><label for=\"fullName\">Full Name</label><input type=\"text\" id=\"fullName\" name=\"fullName\" required></div>\n" +
"                        <div class=\"form-group\"><label for=\"dob\">Date of Birth</label><input type=\"date\" id=\"dob\" name=\"dob\" required></div>\n" +
"                        <div class=\"form-group\" style=\"grid-column: 1 / -1;\"><label for=\"pan\">PAN Card Number</label><input type=\"text\" id=\"pan\" name=\"pan\" required></div>\n" +
"                        <div class=\"form-group\"><label>ID Proof</label><label for=\"idProof\" class=\"file-upload-group\"><i class=\"fas fa-cloud-upload-alt\"></i><span class=\"file-upload-label\">Click to upload</span><div class=\"file-name\" id=\"idProof-fileName\"></div></label><input type=\"file\" id=\"idProof\" name=\"idProof\" required></div>\n" +
"                        <div class=\"form-group\"><label>Address Proof</label><label for=\"addressProof\" class=\"file-upload-group\"><i class=\"fas fa-cloud-upload-alt\"></i><span class=\"file-upload-label\">Click to upload</span><div class=\"file-name\" id=\"addressProof-fileName\"></div></label><input type=\"file\" id=\"addressProof\" name=\"addressProof\" required></div>\n" +
"                    </div>\n" +
"                    <button type=\"submit\" class=\"submit-btn\"><i class=\"fas fa-lock\"></i>Submit for Verification</button>\n" +
"                    <button type=\"button\" class=\"back-btn\">Back to Dashboard</button>\n" +
"                </form>\n" +
"            </div>\n" +
"        </div>\n" +
"    </div>\n" +
"\n" +
"    <script>\n" +
"        document.addEventListener('DOMContentLoaded', function() {\n" +
"            // Section elements\n" +
"            const sections = document.querySelectorAll('.content-section');\n" +
"            const dashboardSection = document.getElementById('dashboard-section');\n" +
"\n" +
"            // Button elements\n" +
"            const showLoanBtn = document.getElementById('show-loan-form');\n" +
"            const showKycBtn = document.getElementById('show-kyc-form');\n" +
"            const backBtns = document.querySelectorAll('.back-btn');\n" +
"\n" +
"            // File input elements for KYC form\n" +
"            const idProofInput = document.getElementById('idProof');\n" +
"            const addressProofInput = document.getElementById('addressProof');\n" +
"            const idProofFileName = document.getElementById('idProof-fileName');\n" +
"            const addressProofFileName = document.getElementById('addressProof-fileName');\n" +
"\n" +
"            // Function to switch between sections\n" +
"            const showSection = (sectionId) => {\n" +
"                sections.forEach(section => {\n" +
"                    section.classList.remove('active');\n" +
"                });\n" +
"                document.getElementById(sectionId).classList.add('active');\n" +
"            };\n" +
"\n" +
"            // Event Listeners for dashboard cards\n" +
"            showLoanBtn.addEventListener('click', (e) => {\n" +
"                e.preventDefault();\n" +
"                showSection('loan-section');\n" +
"            });\n" +
"\n" +
"            showKycBtn.addEventListener('click', (e) => {\n" +
"                e.preventDefault();\n" +
"                showSection('kyc-section');\n" +
"            });\n" +
"\n" +
"            // Event Listeners for all \"Back to Dashboard\" buttons\n" +
"            backBtns.forEach(btn => {\n" +
"                btn.addEventListener('click', () => {\n" +
"                    showSection('dashboard-section');\n" +
"                });\n" +
"            });\n" +
"\n" +
"            // Event listeners for KYC file inputs to show file names\n" +
"            idProofInput.addEventListener('change', function() {\n" +
"                if (this.files.length > 0) {\n" +
"                    idProofFileName.textContent = 'File: ' + this.files[0].name;\n" +
"                } else {\n" +
"                    idProofFileName.textContent = '';\n" +
"                }\n" +
"            });\n" +
"\n" +
"            addressProofInput.addEventListener('change', function() {\n" +
"                if (this.files.length > 0) {\n" +
"                    addressProofFileName.textContent = 'File: ' + this.files[0].name;\n" +
"                } else {\n" +
"                    addressProofFileName.textContent = '';\n" +
"                }\n" +
"            });\n" +
"        });\n" +
"    </script>\n" +
"\n" +
"</body>\n" +
"</html>");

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