package login;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;



@WebServlet("/reg")
public class RegServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	
	 public  static final String URL="jdbc:mysql://localhost:3306/userdb";
	    public  static  final String  USERNAME="root";
	    public  static final String PASSWORD="root";
	    
	    Connection connection;
    public RegServlet() {
        super();
        
    }

	
    
    public void init(ServletConfig config) throws ServletException {
		
		  try {
		 connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);
		} catch (SQLException e) {
			
			e.printStackTrace();
		}

	}

	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		
		String fname=req.getParameter("fname");
		String lname=req.getParameter("lname");
		String uname=req.getParameter("uname");
		String pword=req.getParameter("pword");
		
		
		try {
			PreparedStatement preparedStatement=connection.prepareStatement("insert into userinfo values(?,?,?,?)");
			preparedStatement.setString(1, fname);
			preparedStatement.setString(2, lname);
			preparedStatement.setString(3, uname);
			preparedStatement.setString(4, pword);
			
			
			preparedStatement.executeUpdate();
			
			
			 PrintWriter pW= res.getWriter();

			 
			 pW.println("Registration successfully");
			 
			 pW.println("<a href=\"login.html\">Login</a>");
			
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		
		
		
		
		
		
		
	}

}
