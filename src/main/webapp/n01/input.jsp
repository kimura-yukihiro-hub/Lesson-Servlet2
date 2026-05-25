<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
String userName = (String) session.getAttribute("userName");
if (userName == null) {
	userName = "";
}
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="name-input" method="post">
		名前:<input type="text" name="userName"> <input type="submit"
			value="送信">
	</form>

</body>
</html>