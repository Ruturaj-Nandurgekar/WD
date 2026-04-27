import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/url")
public class url extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public url() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String age = request.getParameter("age");
		String gender = request.getParameter("gender");
		String course = request.getParameter("course");

		// If no request values then check Session
		if (name == null) {
			HttpSession session = request.getSession(false);

			if (session != null) {
				name = (String) session.getAttribute("name");
				email = (String) session.getAttribute("email");
				age = (String) session.getAttribute("age");
				gender = (String) session.getAttribute("gender");
				course = (String) session.getAttribute("course");
			}
		}

		// If cookie request
		if (request.getParameter("cookie") != null) {

			Cookie[] ck = request.getCookies();

			if (ck != null) {
				for (Cookie c : ck) {
					if (c.getName().equals("name"))
						name = c.getValue();

					if (c.getName().equals("email"))
						email = c.getValue();
				}
			}
		}

		out.println("<html><body style='font-family:Arial;'>");
		out.println("<h2>Student Details</h2>");

		out.println("<p><b>Name:</b> " + name + "</p>");
		out.println("<p><b>Email:</b> " + email + "</p>");
		out.println("<p><b>Age:</b> " + age + "</p>");
		out.println("<p><b>Gender:</b> " + gender + "</p>");
		out.println("<p><b>Course:</b> " + course + "</p>");

		out.println("</body></html>");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}