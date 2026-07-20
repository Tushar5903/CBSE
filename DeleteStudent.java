import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
import java.sql.*;

public class DeleteStudent extends HttpServlet {
    
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        
        res.sendRedirect("/CBSE/delete.html");
    }
    
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        
        Connection c = null;
        PreparedStatement ps = null;
        
        out.println("<html><body style='background: black'>");
        
        try {
            int rollno = Integer.parseInt(req.getParameter("rollno"));
            String name = req.getParameter("name");
            
            Class.forName("oracle.jdbc.driver.OracleDriver");
            
            c = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe",
                "first_user",
                "tushar"
            );
            
            ps = c.prepareStatement("DELETE FROM student WHERE rollno=? ");
            
            ps.setInt(1,rollno);
            
            int result = ps.executeUpdate();
            
            if (result > 0){
                out.println("<div style=\"text-align: center; margin: 60px 0px 30px 0px;\"> <a href=\"/CBSE/index.html\" style=\"text-decoration: none;color: white ;font-size: 3rem;   \" >Go To Home</a> </div>");
                out.println("<div style=\"text-align: center; margin: 60px 0px 30px 0px;\"> <a href=\"/CBSE/index.html\" style=\"text-decoration: none;color: white ;font-size: 2rem;   \" >Data is removed from the database </a> </div>");
            } else {
                out.println("<h2 style='color:red;text-align:center;'>Failed to remove Student</h2>");
                out.println("<div style=\"text-align: center; margin: 60px 0px 30px 0px;\"> <a href=\"/CBSE/index.html\" style=\"text-decoration: none;color: white ;font-size: 3rem;   \" >Go To Home</a> </div>");
            }
            res.setHeader("Refresh", "2;url=/CBSE/index.html");
        } catch (Exception e){
            e.printStackTrace(out);
        }
        out.println("</body></html>");
    }
}