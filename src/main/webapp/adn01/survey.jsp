<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="beans.Question"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>アンケート調査</h2>

	<%
	String errorMsg = (String) request.getAttribute("errorMsg");
	%>
	<%
	if (errorMsg != null) {
	%>
	<p style="color: red;"><%=errorMsg%></p>
	<%
	}
	%>

	<form action="SurveyServlet" method="post">
		<p>
			ユーザーID:<br> <input type="text" name="userId">
		</p>
		<p>以下の質問にお答えください:</p>
		<%
		List<Question> questionList = (List<Question>) request.getAttribute("questionList");
		if (questionList != null) {
			for (Question q : questionList) {
		%>
				<div style="margin-bottom: 15px;">
			<label><strong><%=q.getQuestionText()%></strong></label><br> 
		
			<input type="hidden" name="questionIds" value="<%=q.getId()%>">
			
			<input type="text" name="answers" style="width: 300px;" placeholder="回答を入力してください">
		</div>

		<%}
}%>
		<br> <input type="submit" value="回答を送信する">
	</form>

</body>
</html>