<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List, beans.Question, beans.Response"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>アンケート集計結果</title>
</head>
<body>
	<h2>アンケート回答一覧</h2>

	<%
	String errorMsg = (String) request.getAttribute("errorMsg");
	if (errorMsg != null) {
	%>
	<p style="color: red;"><%=errorMsg%></p>
	<%
	}
	%>

	<table border="1" cellpadding="5" cellspacing="0">
		<tr style="background-color: #f2f2f2;">
			<th>ユーザーID</th>
			<th>質問内容</th>
			<th>回答内容</th>
			<th>回答日時</th>
		</tr>
		<%
		List<Response> responseList = (List<Response>) request.getAttribute("responseList");
		List<Question> questionList = (List<Question>) request.getAttribute("questionList");

		if (responseList != null && questionList != null) {
			for (Response res : responseList) {

				String questionText = "不明な質問";
				for (Question q : questionList) {
			if (q.getId() == res.getQuestionId()) {
				questionText = q.getQuestionText();
				break;
			}
				}
				// ★ 修正3：エラーの原因になっていた countMap の行を削除しました
		%>

		<tr>
			<td><%=res.getUserId()%></td>
			<td><%=questionText%></td>
			<td><strong><%=res.getAnswer()%></strong></td>
			<td><%=res.getSubmittedAt()%></td>
		</tr>
		<%
		}
		} else {
		%>
		<tr>
			<td colspan="4">回答データがありません。</td>
		</tr>
		<%
		}
		%>
	</table>

	<p style="color: green;">ご協力ありがとうございました。</p>

</body>
</html>
