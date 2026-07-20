import javax.servlet.http.*;
import javax.servlet.*;
import javax.servlet.ServletException;
import java.io.*;
import java.sql.*;

public class AllStudent extends HttpServlet {
    public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<html><body style=\" background: black; color: white; \">");
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection c=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","first_user","tushar");
            
            Statement s = c.createStatement();
            
            ResultSet rs = s.executeQuery("select * from student");
            ResultSetMetaData rsmd = rs.getMetaData();

	    out.println("<div style=\"text-align: center; margin: 60px 0px 30px 0px;\"> <a href=\"/CBSE/index.html\" style=\"text-decoration: none;color: white ;font-size: 3rem;   \" >Go To Home</a> </div>");
	    out.println("<div style=\"display:flex; justify-content:center;\">");
            out.println("<table border=\"1\" cellspacing=\"0\" cellpadding=\"10\">");
            out.println("<tr>");
            
            for (int i=1; i<=rsmd.getColumnCount(); i++){
                out.println("<th>" + rsmd.getColumnName(i)+"</th>");
            }
            out.println("</tr>");
            while (rs.next()){
                out.println("<tr>");
                for (int i = 1; i <= rsmd.getColumnCount(); i++) {
                    out.println("<td style=\"text-align:center\">" + rs.getString(i) + "</td>");
                }
                out.println("</tr>");
            }
        } catch (Exception e){
            System.out.println(e);
        }
        
        out.println("</table>"); 
	out.println("</div>");
	out.println("</body></html>");  

    
 }
}