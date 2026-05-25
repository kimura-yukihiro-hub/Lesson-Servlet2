package n02;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import beans.Favorite;

/**
 * Servlet implementation class FavoriteServlet
 */
@WebServlet("/n02/FavoriteServlet")
public class FavoriteServlet extends HttpServlet {
	public void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		
		String name = request.getParameter("name");
		String url = request.getParameter("url");
		
		if (name != null && !name.isEmpty() && url != null && !url.isEmpty()) {
			HttpSession session = request.getSession();
			
			@SuppressWarnings("unchecked")
			List<Favorite> list = (List<Favorite>) session.getAttribute("favoriteList");
					if (list == null) {
						list = new ArrayList<>();
					}
			
			list.add(new Favorite(name, url));
			session.setAttribute("favoriteList", list);
		}
		
		response.sendRedirect("favorites.jsp");
	}

}
