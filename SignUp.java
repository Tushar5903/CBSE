import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
import java.sql.*;
import com.oreilly.servlet.*;

public class SignUp extends HttpServlet {
    public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        PrintWriter out = res.getWriter();
	res.setContentType("text/html");

        String path = getServletContext().getRealPath("/file");
        MultipartRequest mpr = new MultipartRequest(req,path,500*1024*1024);
        
        String path1 = mpr.getOriginalFileName("file");
        String path2 = path + "/" + path1;
        FileInputStream fin = new FileInputStream(path2);
	String username = mpr.getParameter("name");
        String password = mpr.getParameter("pass");
        String fileName = mpr.getOriginalFileName("file");
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection c = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","first_user","tushar");
            PreparedStatement ps = c.prepareStatement("insert into logindata values(?,?,?)");
            ps.setBinaryStream(3,fin,fin.available());
            ps.setString(1,username);
	    ps.setString(2,password);
            ps.executeUpdate();
            c.close();

	    res.setHeader("Refresh", "2;url=/CBSE/login.html");

	    out.println("<html><body style='background:black; color:white;'>");
            out.println("<h3 style='color:green;'>Sign Up Successful! Welcome, " + username + "</h3>");
            out.println("<a href='/CBSE/login.html' style='color:white;font-size:2rem; text-decoration: none;>Back to Login</a>");
            out.println("</body></html>");


        } catch (Exception e){
            
        }
        
        out.println("<html><body>");
        out.println("Image saved successfully");
        out.println("</body></html>");
    }
}