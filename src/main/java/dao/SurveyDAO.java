package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import beans.Question;
import beans.Response;

public class SurveyDAO {

	private Connection getConnection() throws NamingException, SQLException {
		InitialContext context = new InitialContext();

		DataSource ds = (DataSource) context.lookup("java:comp/env/jdbc/chapter17");
		return ds.getConnection();
	}

	public List<Question> getAllQuestions() {
		List<Question> list = new ArrayList<>();
		String sql = "select id, question_text from questions order by id asc";

		try (
				Connection con = getConnection();
				PreparedStatement st = con.prepareStatement(sql);
				ResultSet rs = st.executeQuery()) {

			while (rs.next()) {
				Question q = new Question();
				q.setId(rs.getInt("id"));
				q.setQuestionText(rs.getString("question_text"));
				list.add(q);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}

	public boolean insertResponse(Response response) {
		String sql = "INSERT INTO responses (user_id, question_id, answer) VALUES (?, ?, ?)";
		int result = 0;

		try (Connection con = getConnection();
				PreparedStatement st = con.prepareStatement(sql)) {

			st.setString(1, response.getUserId());
			st.setInt(2, response.getQuestionId());
			st.setString(3, response.getAnswer());
			result = st.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result > 0;
	}

	public List<Response> getResponseCounts() {
		List<Response> list = new ArrayList<>();
		String sql = "select id, user_id, question_id, answer, submitted_at from responses order by submitted_at desc";

		try (Connection con = getConnection();
				PreparedStatement st = con.prepareStatement(sql);
				ResultSet rs = st.executeQuery()) {

			while (rs.next()) {
				Response res = new Response();
				res.setId(rs.getInt("id"));
				res.setUserId(rs.getString("user_id"));
				res.setQuestionId(rs.getInt("question_id"));
				res.setAnswer(rs.getString("answer"));
				res.setSubmittedAt(rs.getTimestamp("submitted_at"));
				list.add(res);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
}