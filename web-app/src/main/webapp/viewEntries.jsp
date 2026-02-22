<%@ page import="java.util.ArrayList" %>
<%@ page import="com.services.JournalEntry" %>
<%
    ArrayList<JournalEntry> entries = 
        (ArrayList<JournalEntry>) request.getAttribute("entries");
%>

<!DOCTYPE html>
<html>
<head>
    <title>My Journal Entries</title>
    <style>
        body { font-family: Arial; background: #f4f6f8; padding: 30px; }
        .entry {
            background: white;
            padding: 15px;
            margin-bottom: 15px;
            border-radius: 6px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.05);
        }
    </style>
</head>
<body>

<h2>My Entries</h2>

<% if (entries != null && !entries.isEmpty()) {
       for (JournalEntry e : entries) { %>

    <div class="entry">
        <strong>ID:</strong> <%= e.entryID %><br>
        <strong>Title:</strong> <%= e.title %><br>
        <strong>Content:</strong> <%= e.content %>
    </div>

<%   }
   } else { %>

    <p>No entries found.</p>

<% } %>

</body>
</html>