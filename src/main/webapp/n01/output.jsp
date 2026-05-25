<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
String userName = (String) session.getAttribute("userName");
if (userName == null) {
	userName = "ゲスト";
}
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>
		こんにちは、<%=userName%>さん！
	</h2>
	<a href="input.jsp">戻る</a>

</body>
</html>