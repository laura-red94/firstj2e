<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Vue sur les contacts</title>
</head>
<body>
 <% 	//récuperer les donnees du formaulaire
 		String prenom = request.getParameter("prenom");
		String nom = request.getParameter("nom");
		String mail = request.getParameter("mail");
		String tel = request.getParameter("tel");
		String message = request.getParameter("message");
	%>
	<h1>Tableau de contact</h1>
	<table border='1'>
		<tr>
			<th>Prenom</th>
			<th>Nom</th>
			<th>Mail</th>
			<th>Telephone</th>
			<th>Message</th>
		</tr>
		<tr>
			<td><%=prenom %></td>
			<td><%=nom %></td>
			<td><%=mail %></td>
			<td><%=tel %></td>
			<td><%=message %></td>
		</tr>
	</table>
</body>
</html>