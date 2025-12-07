<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String user = (String) session.getAttribute("user");
    String message = (String) request.getAttribute("message");
    if (message == null) message = request.getParameter("message");
    String error = (String) request.getAttribute("error");
    if (error == null) error = request.getParameter("error");
%>
<html>
<head>
    <title>首页</title>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css" />
</head>
<body>
<div class="card">
    <div class="home-hero">
        <h2>欢迎使用 demo</h2>

        <% if (message != null && !message.trim().isEmpty()) { %>
            <div class="note"><%=(message) %></div>
        <% } %>

        <% if (error != null && !error.trim().isEmpty()) { %>
            <div class="error"><%=(error) %></div>
        <% } %>

        <% if (user == null) { %>
            <p>您当前未登录。</p>
            <div class="home-actions">
                <a class="btn" href="${pageContext.request.contextPath}/login">去登录</a>
            </div>
        <% } else { %>
            <p>你好，<strong><%=(user) %></strong>！</p>
            <div class="home-actions">
                <form method="post" action="${pageContext.request.contextPath}/logout" style="display:inline;">
                    <button class="btn" type="submit">退出登录</button>
                </form>
                <a class="btn btn-ghost" href="${pageContext.request.contextPath}/profile">个人中心</a>
            </div>
        <% } %>
    </div>

    <hr/>

    <div>
        <h3>功能</h3>
        <ul>
            <li>修改信息</li>
            <li>新建用户</li>
        </ul>
    </div>
</div>
</body>
</html>

