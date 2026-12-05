package murach.cart;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import murach.data.ProductIO;
import murach.model.Cart;
import murach.model.LineItem;
import murach.model.Product;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ServletContext sc = getServletContext();
        String productsPath = sc.getRealPath("/WEB-INF/products.txt");

        String action = request.getParameter("action");
        if (action == null) {
            action = "cart";
        }

        String url = "/cart/index.jsp";
        if (action.equals("shop")) {
            HttpSession session = request.getSession();
            if (session.getAttribute("products") == null) {
                ArrayList<Product> products = ProductIO.getProducts(productsPath);
                session.setAttribute("products", products);
            }
            url = "/cart/index.jsp";
        } else if (action.equals("cart")) {
            String productCode = request.getParameter("productCode");
            String quantityString = request.getParameter("quantity");

            HttpSession session = request.getSession();
            Cart cart = (Cart) session.getAttribute("cart");
            if (cart == null) {
                cart = new Cart();
            }

            if (productCode != null && !productCode.trim().isEmpty()) {
                Product product = ProductIO.getProduct(productCode.trim(), productsPath);
                if (product == null) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                    return;
                }

                int quantity = 1;
                boolean isUpdateOrRemove = (quantityString != null);

                if (isUpdateOrRemove) {
                    try {
                        quantity = Integer.parseInt(quantityString.trim());
                        if (quantity < 0) {
                            quantity = 1;
                        }
                    } catch (NumberFormatException nfe) {
                        quantity = 1;
                    }
                } else {
                    for (LineItem item : cart.getItems()) {
                        if (item.getProduct() != null
                                && item.getProduct().getCode().equals(product.getCode())) {
                            quantity = item.getQuantity() + 1;
                            break;
                        }
                    }
                }

                LineItem lineItem = new LineItem(product, quantity);
                if (quantity > 0) {
                    cart.addItem(lineItem);
                } else if (quantity == 0) {
                    cart.removeItem(lineItem);
                }
            }

            session.setAttribute("cart", cart);
            url = "/cart/cart.jsp";
        } else if (action.equals("checkout")) {
            url = "/cart/checkout.jsp";
        }

        sc.getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
