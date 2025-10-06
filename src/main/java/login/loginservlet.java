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
import java.sql.ResultSet;
import java.sql.SQLException;


@WebServlet("/login")
public class loginservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	 public  static final String URL="jdbc:mysql://localhost:3306/userdb";
	    public  static  final String  USERNAME="root";
	    public  static final String PASSWORD="root";
	
	Connection connection;
    public loginservlet() {
        super();
       
    }

	
	public void init(ServletConfig config) throws ServletException {
		
		  try {
		connection=DriverManager.getConnection(URL,USERNAME,PASSWORD);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
	
	        
		  String uname=req.getParameter("uname");
		    
		  String pword=req.getParameter("pword");
		  
		 PrintWriter pW= res.getWriter();
		 
		 
		 String queryString="select * from userinfo where uname=?";
		 
		 try {
			PreparedStatement  preparedStatement= connection.prepareStatement(queryString);
			
			preparedStatement.setString(1, uname);
			ResultSet resultSet=preparedStatement.executeQuery();
			
			if(resultSet.next()) {
				pW.println("welcome :"+uname);
				
				
			}else {
				
				pW.println("<html><body><h2>Invalid details</h2></body></html>");
			}
			
				
				
				
				
				
				
				
				
				
			
			
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		 
		 
		  
		  
		  
		  
		  
		  
		  
		  
		  
		    
		    
		
		
	}

}
