import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
import java.sql.*;
import com.oreilly.servlet.*;

public class LoginInfo extends HttpServlet {
    InputStream f = null;
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try{
            
        String name = req.getParameter("name");
        String pass = req.getParameter("pass");
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection c = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","first_user","tushar");
            
            
            PreparedStatement ps = c.prepareStatement("SELECT * FROM logindata WHERE name=? AND pass=?");
            ps.setString(1,name);
            ps.setString(2,pass);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()){
                String path = getServletContext().getRealPath("/");
                f=rs.getBinaryStream("img");
                FileOutputStream f1 = new FileOutputStream(path + File.separator + "abc123.jpg");
                int i=0;
                while((i=f.read()) != -1){
                    f1.write(i);
                }
                res.sendRedirect("/CBSE/index.html");
            } else {
                c.close();
                res.sendRedirect("/CBSE/err.html");
            }
        }catch (Exception e){
            System.out.println(e);
        }
        
    }
}