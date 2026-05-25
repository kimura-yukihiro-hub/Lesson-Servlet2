<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="beans.Favorite"%>
<%-- ★この3行を追加して、セッションからリストを取り出します --%>
<%
List<Favorite> list = (List<Favorite>) session.getAttribute("favoriteList");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>お気に入り登録</title>
</head>
<body>
	<h2>お気に入り登録</h2>

	<form action="FavoriteServlet" method="post">
		名前:<input type="text" name="name" style="width: 150px;"> URL:<input
			type="text" name="url" style="width: 250px;"> <input
			type="submit" value="追加">
	</form>

	<h3>登録一覧</h3>
	<ul>
		<%
		if (list != null) {
			for (Favorite fav : list) {
		%>
		<li><a href="<%=fav.getUrl()%>" target="_blank"><%=fav.getName()%></a></li>
		<%
}
}
%>
	</ul>

	<form action="ClearServlet" method="post">
		<input type="submit" value="クリア">
	</form>

</body>
</html>
