import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/employee")
public class EmployeeRegistration extends HttpServlet{
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException
	{
		  String id = req.getParameter("id");
	        String name = req.getParameter("name");
	        String department = req.getParameter("department");
	        String gender = req.getParameter("gender");
	        
	        String[] skills = req.getParameterValues("skills");
	        String email = req.getParameter("email");
	        
	        res.setContentType("text/html;charset=UTF-8");
	        
	        PrintWriter out = res.getWriter();
	        
	        out.print("<html>");
	        out.print("<body>");
	        
	        out.print("<h1>Employee Registration Details</h1>");
	        
	        out.print("<h3>Employee ID : " + id + "</h3>");
	        out.print("<h3>Employee Name : " + name + "</h3>");
	        out.print("<h3>Department : " + department + "</h3>");
	        out.print("<h3>Gender : " + gender + "</h3>");
	        
	        out.println("<h3>Skills :</h3>");

	        if (skills != null) {
	            for (String skill : skills) {
	                out.println("<p>" + skill + "</p>");
	            }
	        } else {
	            out.println("<p>No skills selected</p>");
	        }

	        out.println("<h3>Email ID: " + email + "</h3>");

	        out.println("</body>");
	        out.println("</html>");
	        
	}
}
