<%@ page import="com.services.JournalEntry" %>
<%
    JournalEntry result = 
        (JournalEntry) request.getAttribute("searchResult");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Search Entry</title>
    <style>
        body { font-family: Arial; background: #f4f6f8; padding: 30px; }
        .card {
            background: white;
            padding: 20px;
            width: 400px;
            border-radius: 6px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.05);
        }
    </style>
</head>
<body>

<div class="card">
    <h2>Search Entry</h2>

    <form action="searchEntry" method="post">
        <input type="text" name="query" placeholder="Search by ID..." required>
        <button type="submit">Search</button>
    </form>

    <br>

    <% if (result != null) { %>
        <hr>
        <strong>ID:</strong> <%= result.entryID %><br>
        <strong>Title:</strong> <%= result.title %><br>
        <strong>Content:</strong> <%= result.content %>
    <% } %>
</div>

</body>
</html>