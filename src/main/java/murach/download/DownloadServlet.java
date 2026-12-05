package murach.download;

import java.io.IOException;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import murach.business.User;
import murach.data.ProductIO;
import murach.data.UserIO;
import murach.model.Product;
import murach.util.CookieUtil;

@WebServlet("/download")
public class DownloadServlet extends HttpServlet {

    private static final int THREE_YEARS_IN_SECONDS = 60 * 60 * 24 * 365 * 3;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "viewAlbums";
        }

        String url = "/download/index.jsp";
        if (action.equals("viewAlbums")) {
            url = "/download/index.jsp";
        } else if (action.equals("checkUser")) {
            url = checkUser(request, response);
        } else if (action.equals("viewCookies")) {
            url = "/download/view_cookies.jsp";
        } else if (action.equals("deleteCookies")) {
            url = deleteCookies(request, response);
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        if (action == null) {
            action = "viewAlbums";
        }

        String url = "/download/index.jsp";
        if (action.equals("registerUser")) {
            url = registerUser(request, response);
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    private String checkUser(HttpServletRequest request, HttpServletResponse response) {
        ServletContext sc = getServletContext();
        String productCode = request.getParameter("productCode");
        String productPath = sc.getRealPath("/WEB-INF/products.txt");
        Product product = ProductIO.getProduct(productCode, productPath);
        if (product == null) {
            return "/download/index.jsp";
        }

        HttpSession session = request.getSession();
        session.setAttribute("product", product);

        User user = (User) session.getAttribute("user");
        if (user == null) {
            Cookie[] cookies = request.getCookies();
            String emailAddress = CookieUtil.getCookieValue(cookies, "userEmail");
            if (emailAddress == null || emailAddress.isEmpty()) {
                return "/download/register.jsp";
            }
            String userPath = sc.getRealPath("/WEB-INF/EmailList.txt");
            user = UserIO.getUser(emailAddress, userPath);
            if (user == null) {
                return "/download/register.jsp";
            }
            session.setAttribute("user", user);
        }

        return "/download/" + product.getCode() + "_download.jsp";
    }

    private String registerUser(HttpServletRequest request, HttpServletResponse response) {
        String email = trimParam(request.getParameter("email"));
        String firstName = trimParam(request.getParameter("firstName"));
        String lastName = trimParam(request.getParameter("lastName"));

        User user = new User(firstName, lastName, email);

        ServletContext sc = getServletContext();
        String path = sc.getRealPath("/WEB-INF/EmailList.txt");
        UserIO.add(user, path);

        HttpSession session = request.getSession();
        session.setAttribute("user", user);

        Cookie emailCookie = new Cookie("userEmail", CookieUtil.encodeCookieValue(email));
        emailCookie.setMaxAge(THREE_YEARS_IN_SECONDS);
        emailCookie.setPath("/");
        response.addCookie(emailCookie);

        Cookie firstNameCookie = new Cookie("firstNameCookie", CookieUtil.encodeCookieValue(firstName));
        firstNameCookie.setMaxAge(THREE_YEARS_IN_SECONDS);
        firstNameCookie.setPath("/");
        response.addCookie(firstNameCookie);

        Product product = (Product) session.getAttribute("product");
        if (product == null) {
            return "/download/index.jsp";
        }
        return "/download/" + product.getCode() + "_download.jsp";
    }

    private String deleteCookies(HttpServletRequest request, HttpServletResponse response) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                cookie.setMaxAge(0);
                cookie.setPath("/");
                response.addCookie(cookie);
            }
        }

        HttpSession session = request.getSession(false);
        if (session != null) {
            session.removeAttribute("user");
        }

        return "/download/delete_cookies.jsp";
    }

    private String trimParam(String value) {
        return value == null ? "" : value.trim();
    }
}
