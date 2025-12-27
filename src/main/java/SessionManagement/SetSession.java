package SessionManagement;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.http.HttpResponse;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class SetSession extends HttpServlet{
	
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
		String Name = req.getParameter("UserName");
		PrintWriter out = res.getWriter();
		HttpSession session = req.getSession();
		session.setAttribute("UserName", Name);
		out.print("Sucessfully Session Created");
	}
	

}
