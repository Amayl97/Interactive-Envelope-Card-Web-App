<%@ page import="com.eid.model.Greetings" %>
<%
    Greetings greeting = (Greetings) request.getAttribute("greeting");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
   <link rel="stylesheet" href="<%= request.getContextPath() %>/card.css">
</head>
<body>
    <div class="container">
        <div class="wrapper">
            <div class="envelope">
                <div class="card">
               <%if(greeting.getReceiverName() == "noone") {%>
               <p>Dear</p>
               <% }else{%>
                    <p>Dear <%= greeting.getReceiverName() %></p>
                    <% }%>
                    <p><%= greeting.getMessage() %></p>
                    <p> ~<%= greeting.getSenderName() %></p>
                </div>
            </div>
            <div class="front"></div>
        </div>
    </div>
    
    <%
    String fullLink = (String) request.getAttribute("fullLink");
%>
    <div class="share-section">
    <input type="text" id="shareLink"
           value="http://localhost:8080<%= fullLink %>"
           readonly>

    <button id="copyBtn">Copy Link</button>
    <a href="<%= request.getContextPath() %>/index.jsp" class="">Make card</a>

    <p id="copyMessage" class="hidden">Link copied successfully!</p>
</div>

<script src="<%= request.getContextPath() %>/copy.js"></script>
</body>
</html>