package StudentLoginLogout;

import javax.servlet.http.HttpServlet;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
		System.out.println("Session before invalidate: "+session);
		
		if(session!=null)
		{
			session.invalidate();
		}
		
		System.out.println("Session after invalidate: "+request.getSession(false));
		
		response.setHeader("Cache-Control", "no-cache,no-store,must-revalidate");
		response.setHeader("Pragma", "no-cache");  //Http 1.0
		response.setDateHeader("Expires", 0);      //Proxies
		
		//Redirect to login page(do not write directly to output)
		response.sendRedirect("login.jsp");
	}

}
