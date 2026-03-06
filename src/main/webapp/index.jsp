<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.example.hibernate.bookProject.model.Book" %>
<!DOCTYPE html>
<html>
<head>
    <title>Бібліотека книг</title>
</head>
<body>

<%
    Book book = (Book) request.getAttribute("book");
    boolean isEdit = book != null;
%>

<h2><%= isEdit ? "Редагувати книгу" : "Додати книгу" %></h2>

<form method="post" action="<%= isEdit ? "update" : "insert" %>">
    <% if (isEdit) { %>
    <input type="hidden" name="id" value="<%= book.getId() %>">
    <% } %>
    <table>
        <tr>
            <td>Назва:</td>
            <td><input type="text" name="title" required
                       value="<%= isEdit ? book.getTitle() : "" %>"></td>
        </tr>
        <tr>
            <td>Автор:</td>
            <td><input type="text" name="author" required
                       value="<%= isEdit ? book.getAuthor() : "" %>"></td>
        </tr>
        <tr>
            <td>Рік:</td>
            <td><input type="number" name="year" required min="1000" max="2099"
                       value="<%= isEdit ? book.getYear() : "" %>"></td>
        </tr>
        <tr>
            <td>Жанр:</td>
            <td><input type="text" name="genre" required
                       value="<%= isEdit ? book.getGenre() : "" %>"></td>
        </tr>
        <tr>
            <td>Сторінок:</td>
            <td><input type="number" name="pages" required min="1"
                       value="<%= isEdit ? book.getPages() : "" %>"></td>
        </tr>
        <tr>
            <td>Опис:</td>
            <td><textarea name="description" rows="3" cols="30"
            ><%= isEdit ? book.getDescription() : "" %></textarea></td>
        </tr>
        <tr>
            <td></td>
            <td>
                <input type="submit" value="<%= isEdit ? "Зберегти" : "Додати" %>">
                &nbsp;<a href="list">Скасувати</a>
            </td>
        </tr>
    </table>
</form>

</body>
</html>