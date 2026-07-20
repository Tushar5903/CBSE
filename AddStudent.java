import javax.servlet.http.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.*;
import java.sql.*;

public class AddStudent extends HttpServlet {


public void doGet(HttpServletRequest req, HttpServletResponse res)
        throws ServletException, IOException {


    res.sendRedirect("/CBSE/form.html");
}

    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        Connection c = null;
        PreparedStatement ps = null;

        out.println("<html><body>");
        out.println("<style>");
        out.println("body { background:black; color:white; font-family:Arial; }");
        out.println(".home { text-align:center; margin-top:20px; }");
        out.println(".home a { color:white; font-size:2.5rem; text-decoration:none; }");
        out.println(".home a:hover { background: linear-gradient(45deg,#ff006e,#fb5607,#ffbe0b,#06ffa5,#118ab2,#8338ec); -webkit-background-clip:text; -webkit-text-fill-color:transparent; }");
        out.println("</style>");

        try {
            int rollno = Integer.parseInt(req.getParameter("rollno"));
            String name = req.getParameter("name");

            double english = Double.parseDouble(req.getParameter("english"));
            double hindi = Double.parseDouble(req.getParameter("hindi"));
            double social = Double.parseDouble(req.getParameter("social_science"));
            double maths = Double.parseDouble(req.getParameter("maths"));
            double science = Double.parseDouble(req.getParameter("science"));
            double computer = Double.parseDouble(req.getParameter("computer"));

            double percentage = (english + hindi + social + maths + science + computer) / 6;

            String division;
            if (percentage >= 60) division = "First";
            else if (percentage >= 50) division = "Second";
            else if (percentage >= 40) division = "Third";
            else division = "Fail";

            Class.forName("oracle.jdbc.driver.OracleDriver");

            c = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe",
                "first_user",
                "tushar"
            );

            ps = c.prepareStatement(
                "INSERT INTO student VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
            );

            ps.setInt(1, rollno);
            ps.setString(2, name);
            ps.setDouble(3, english);
            ps.setDouble(4, hindi);
            ps.setDouble(5, social);
            ps.setDouble(6, maths);
            ps.setDouble(7, science);
            ps.setDouble(8, computer);
            ps.setDouble(9, percentage);
            ps.setString(10, division);

            int result = ps.executeUpdate();

            if (result > 0) {
                out.println("<div class='home'> <a href='/CBSE/index.html' >Go To Home</a> </div>");
                out.println("<div style=\"text-align: center; margin: 60px 0px 30px 0px;\"> <a href=\"/CBSE/index.html\" style=\"text-decoration: none;color: white ;font-size: 2rem;   \" >Data is added to the database </a> </div>");
            } else {
                out.println("<h2 style='color:red;text-align:center;'>Failed to Add Student</h2>");
            }
            res.setHeader("Refresh", "2;url=/CBSE/index.html");

        } catch (Exception e) {
            e.printStackTrace(out);
        }
        out.println("</body></html>");

    }
}