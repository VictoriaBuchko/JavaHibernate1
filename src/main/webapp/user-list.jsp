<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.hibernate.bookProject.model.Book" %>
<!DOCTYPE html>
<html>
<head>
    <title>Список книг</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #999; padding: 6px 10px; text-align: left; }
    </style>
</head>
<body>

<h2>Бібліотека книг</h2>

<a href="new">Додати книгу</a>
<hr>

<h3>Пошук</h3>
<form method="get" action="search">
    Назва: <input type="text" name="title"
                  value="<%= request.getParameter("title") != null ? request.getParameter("title") : "" %>">
    Автор: <input type="text" name="author"
                  value="<%= request.getParameter("author") != null ? request.getParameter("author") : "" %>">
    Рік: <input type="text" name="year" size="5"
                value="<%= request.getParameter("year") != null ? request.getParameter("year") : "" %>">
    Жанр: <input type="text" name="genre"
                 value="<%= request.getParameter("genre") != null ? request.getParameter("genre") : "" %>">
    Стор.: <input type="text" name="pages" size="5"
                  value="<%= request.getParameter("pages") != null ? request.getParameter("pages") : "" %>">
    Слово в описі: <input type="text" name="keyword"
                          value="<%= request.getParameter("keyword") != null ? request.getParameter("keyword") : "" %>">
    <input type="submit" value="Знайти">
    &nbsp;<a href="list">Скинути</a>
</form>

<hr>

<h3>Список книг</h3>
<%
    List<Book> books = (List<Book>) request.getAttribute("listBooks");
%>

<table>
    <tr>
        <th>ID</th>
        <th>Назва</th>
        <th>Автор</th>
        <th>Рік</th>
        <th>Жанр</th>
        <th>Сторінок</th>
        <th>Опис</th>
        <th>Дії</th>
    </tr>
    <% if (books == null || books.isEmpty()) { %>
    <tr><td colspan="8">Книги не знайдені</td></tr>
    <% } else {
        for (Book b : books) { %>
    <tr>
        <td><%= b.getId() %></td>
        <td><%= b.getTitle() %></td>
        <td><%= b.getAuthor() %></td>
        <td><%= b.getYear() %></td>
        <td><%= b.getGenre() %></td>
        <td><%= b.getPages() %></td>
        <td><%= b.getDescription() %></td>
        <td>
            <a href="edit?id=<%= b.getId() %>">Змінити</a>
            &nbsp;|&nbsp;
            <a href="delete?id=<%= b.getId() %>"
               onclick="return confirm('Видалити?')">Видалити</a>
        </td>
    </tr>
    <% } } %>
</table>

</body>
</html>