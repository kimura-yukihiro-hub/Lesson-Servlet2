package adn01;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import beans.Question;
import beans.Response;
import dao.SurveyDAO;

/**
 * Servlet implementation class SurveyServlet
 */
@WebServlet("/adn01/SurveyServlet")
public class SurveyServlet extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();

		if (session.getAttribute("answered") != null) {
			request.setAttribute("errorMsg", "アンケートの回答は一人一回までです。すでに回答されています。");

			SurveyDAO dao = new SurveyDAO();
			List<Response> responseList = dao.getResponseCounts();
			List<Question> questionList = dao.getAllQuestions();

			request.setAttribute("responseList", responseList);
			request.setAttribute("questionList", questionList);
			request.getRequestDispatcher("/adn01/result.jsp").forward(request, response);
			return;
		}

		SurveyDAO dao = new SurveyDAO();
		List<Question> questionList = dao.getAllQuestions();

		request.setAttribute("questionList", questionList);
		request.getRequestDispatcher("/adn01/survey.jsp").forward(request, response);
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession();

		if (session.getAttribute("answered") != null) {
			request.setAttribute("errorMsg", "アンケートの回答は一人一回までです。");
			doGet(request, response);
			return;
		}

		String userId = request.getParameter("userId");
		String[] qIds = request.getParameterValues("questionIds");
		String[] answers = request.getParameterValues("answers");

		if (userId == null || userId.isEmpty() || qIds == null) {
			request.setAttribute("errorMsg", "ユーザーIDを入力し、質問にチェックを入れてください。");
			doGet(request, response);
			return;
		}
		SurveyDAO dao = new SurveyDAO();

		for (int i = 0; i < qIds.length; i++) {
			int questionId = Integer.parseInt(qIds[i]);
			String answerText = answers[i];

			Response res = new Response();
			res.setUserId(userId);
			res.setQuestionId(questionId);
			res.setAnswer(answerText);

			dao.insertResponse(res);
		}

		session.setAttribute("answered", true);

		List<Response> responseList = dao.getResponseCounts();
		List<Question> questionList = dao.getAllQuestions();

		request.setAttribute("responseList", responseList);
		request.setAttribute("questionList", questionList);

		request.getRequestDispatcher("/adn01/result.jsp").forward(request, response);
	}

}
