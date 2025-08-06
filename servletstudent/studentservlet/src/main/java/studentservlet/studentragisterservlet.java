package studentservlet;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/servletstudentragister")
public class studentragisterservlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("i");
        String name = req.getParameter("na");
        String phone = req.getParameter("pn");

        HttpSession session = req.getSession();
        session.setAttribute("id", id);
        session.setAttribute("name", name);
        session.setAttribute("phone", phone);

        RequestDispatcher rd = req.getRequestDispatcher("studentdisplay.jsp");
        rd.forward(req, resp);
    }
}
