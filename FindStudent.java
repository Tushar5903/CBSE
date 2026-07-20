import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
import java.sql.*;

public class FindStudent extends HttpServlet {
    
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        
        res.sendRedirect("/CBSE/find.html");
    }
    
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        
        Connection c = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        out.println("<html><body>");
        out.println("<style>");
        out.println("body { background:black; color:white; font-family:Arial; }");
        out.println(".container { width:500px; margin:50px auto; background:#111; padding:20px; border-radius:10px; }");
        out.println(".row { display:flex; justify-content:space-between; padding:10px 0; border-bottom:1px solid #333; }");
        out.println(".label { font-weight:bold; }");
        out.println(".value { color:#ccc; }");
        out.println(".home { text-align:center; margin-top:20px; }");
        out.println(".home a { color:white; font-size:1.5rem; text-decoration:none; }");
        out.println(".home a:hover { background: linear-gradient(45deg,#ff006e,#fb5607,#ffbe0b,#06ffa5,#118ab2,#8338ec); -webkit-background-clip:text; -webkit-text-fill-color:transparent; }");
        out.println("</style>");

        out.println("</head><body>");
        
        try {
            int rollno = Integer.parseInt(req.getParameter("rollno"));
            
            Class.forName("oracle.jdbc.driver.OracleDriver");
            
            c = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","first_user","tushar");
            
            ps = c.prepareStatement("select * from student where rollno=? ");
            
            ps.setInt(1,rollno);
            
            rs = ps.executeQuery();
            
            if (rs.next()){
                out.println("<div class='container'>");
                out.println("<h2 style='text-align:center;'>Student Details</h2>");

                out.println("<div class='row'><div class='label'>Roll No</div><div class='value'>" + rs.getInt("rollno") + "</div></div>");
                out.println("<div class='row'><div class='label'>Name</div><div class='value'>" + rs.getString("name") + "</div></div>");
                out.println("<div class='row'><div class='label'>English</div><div class='value'>" + rs.getDouble("english") + "</div></div>");
                out.println("<div class='row'><div class='label'>Hindi</div><div class='value'>" + rs.getDouble("hindi") + "</div></div>");
                out.println("<div class='row'><div class='label'>Social Science</div><div class='value'>" + rs.getDouble("social_science") + "</div></div>");
                out.println("<div class='row'><div class='label'>Maths</div><div class='value'>" + rs.getDouble("maths") + "</div></div>");
                out.println("<div class='row'><div class='label'>Science</div><div class='value'>" + rs.getDouble("science") + "</div></div>");
                out.println("<div class='row'><div class='label'>Computer</div><div class='value'>" + rs.getDouble("computer") + "</div></div>");
                out.println("<div class='row'><div class='label'>Percentage</div><div class='value'>" + rs.getDouble("percentage") + "</div></div>");
                out.println("<div class='row'><div class='label'>Division</div><div class='value'>" + rs.getString("division") + "</div></div>");

                out.println("<div class='home'><a href='/CBSE/index.html'>Go To Home</a></div>");
                out.println("</div>");
            } else {
                out.println("<h2 style='color:red;text-align:center; margin: 80px 0px'>Failed to Find Student</h2>");
                out.println("<div style=\"text-align: center; margin: 60px 0px 30px 0px;\"> <a href=\"/CBSE/index.html\" style=\"text-decoration: none;color: white ;font-size: 3rem;   \" >Go To Home</a> </div>");
            }
        } catch (Exception e){
            e.printStackTrace(out);
        }
        out.println("</body></html>");
    }
}