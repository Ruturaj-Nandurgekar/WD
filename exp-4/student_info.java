import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/student_info")
public class student_info extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public student_info() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		// Get Form Data
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String age = request.getParameter("age");
		String gender = request.getParameter("gender");
		String course = request.getParameter("course");

		// Create Session
		HttpSession session = request.getSession();
		session.setAttribute("name", name);
		session.setAttribute("email", email);
		session.setAttribute("age", age);
		session.setAttribute("gender", gender);
		session.setAttribute("course", course);

		// Create Cookies
		Cookie c1 = new Cookie("name", name);
		Cookie c2 = new Cookie("email", email);

		response.addCookie(c1);
		response.addCookie(c2);

		out.println("<html><body style='font-family:Arial;'>");
		out.println("<h2>Student Registration Successful</h2>");

		out.println("<p><b>Name:</b> " + name + "</p>");
		out.println("<p><b>Email:</b> " + email + "</p>");
		out.println("<p><b>Age:</b> " + age + "</p>");
		out.println("<p><b>Gender:</b> " + gender + "</p>");
		out.println("<p><b>Course:</b> " + course + "</p><hr>");

		// URL Rewriting
		out.println("<a href='url?name=" + name
				+ "&email=" + email
				+ "&age=" + age
				+ "&gender=" + gender
				+ "&course=" + course
				+ "'>Go Using URL Rewriting</a><br><br>");

		// Hidden Field
		out.println("<form action='url' method='post'>");
		out.println("<input type='hidden' name='name' value='" + name + "'>");
		out.println("<input type='hidden' name='email' value='" + email + "'>");
		out.println("<input type='hidden' name='age' value='" + age + "'>");
		out.println("<input type='hidden' name='gender' value='" + gender + "'>");
		out.println("<input type='hidden' name='course' value='" + course + "'>");
		out.println("<input type='submit' value='Go Using Hidden Field'>");
		out.println("</form><br>");

		// Session Link
		out.println("<a href='url'>Go Using Http Session</a><br><br>");

		// Cookie Link
		out.println("<a href='url?cookie=yes'>Go Using Cookies</a>");

		out.println("</body></html>");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}