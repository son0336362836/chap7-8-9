package murach.email;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import murach.business.Survey;
import murach.business.User;
import murach.data.UserIO;

@WebServlet(urlPatterns = {"/emailList", "/survey"})
public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();
        Date currentDate = new Date();
        request.setAttribute("currentDate", currentDate);

        String action = request.getParameter("action");
        if (action == null) {
            action = "join";
        }

        String url = "/email/index.jsp";
        if (action.equals("join")) {
            url = "/email/index.jsp";
        } else if (action.equals("add")) {
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");
            String dateOfBirth = request.getParameter("dateOfBirth");

            String source = request.getParameter("source");
            String announcements = request.getParameter("announcements") != null ? "Yes" : "No";
            String offers = request.getParameter("offers") != null ? "Yes" : "No";
            String contactMethod = request.getParameter("contactMethod");

            User user = new User(firstName, lastName, email, dateOfBirth);
            Survey survey = new Survey(source, announcements, offers, contactMethod);

            String path = getServletContext().getRealPath("/WEB-INF/EmailList.txt");
            UserIO.add(user, path);
            ArrayList<User> users = UserIO.getUsers(path);

            session.setAttribute("user", user);
            session.setAttribute("survey", survey);
            session.setAttribute("users", users);

            url = "/email/thanks.jsp";
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
