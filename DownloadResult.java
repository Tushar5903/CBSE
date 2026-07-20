import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
import java.sql.*;

public class DownloadResult extends HttpServlet {
    
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        
        res.sendRedirect("/CBSE/DownloadResult.html");

    }
    
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        PrintWriter out = res.getWriter();
        Connection c = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        
        try {
            int rollno = Integer.parseInt(req.getParameter("rollno"));
            
            Class.forName("oracle.jdbc.driver.OracleDriver");
            
            c = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","first_user","tushar");
            
            ps = c.prepareStatement("select * from student where rollno=? ");
            
            ps.setInt(1,rollno);
            
            rs = ps.executeQuery();
            
            res.setContentType("application/vnd.ms-excel");
            res.setHeader("Content-Disposition","attachment; filename = result.xls");
            
            
            if (rs.next()){

                out.println("Roll No \t  "+ rs.getInt("rollno"));
                out.println("Name \t" + rs.getString("name"));
                out.println("English \t" + rs.getDouble("english"));
                out.println("Hindi \t" + rs.getDouble("hindi"));
                out.println("Social Science \t" + rs.getDouble("social_science"));
                out.println("Maths \t" + rs.getDouble("maths"));
                out.println("Science \t" + rs.getDouble("science"));
                out.println("Computer \t" + rs.getDouble("computer"));
                out.println("Percentage \t" + rs.getDouble("percentage"));
                out.println("Division \t" + rs.getString("division"));
            } else {
               RequestDispatcher rd = req.getRequestDispatcher("/404.html");
                rd.forward(req,res);

            }
        } catch (Exception e){
            e.printStackTrace(out);
        }

    }
}