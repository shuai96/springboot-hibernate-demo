<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
// 获取可能由后端设置的错误信息（attribute 或 param）
String loginError = (String) request.getAttribute("error");
if (loginError == null) {
    loginError = request.getParameter("error");
}
%>
<html>
<head>
    <title>登录</title>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css" />
</head>
<body>
<div class="card">
    <h2>用户登录</h2>

    <% if (loginError != null && !loginError.trim().isEmpty()) { %>
        <div class="error"><%= (loginError) %></div>
    <% } %>

    <form method="post" action="${pageContext.request.contextPath}/login" novalidate>
        <div class="form-group">
            <label for="username">用户名</label>
            <input id="username" name="username" type="text" required placeholder="请输入用户名" autocomplete="username" />
        </div>
        <div class="form-group">
            <label for="password">密码</label>
            <input id="password" name="password" type="password" required placeholder="请输入密码" autocomplete="current-password" />
        </div>
        <div class="form-group row-between">
            <label class="checkbox-label"><input type="checkbox" name="remember" value="true" /> 记住我</label>
            <a href="#" class="link-muted">忘记密码?</a>
        </div>
        <div class="actions">
            <div></div>
            <button type="submit">登录</button>
        </div>
    </form>

</div>

<script src="${pageContext.request.contextPath}/js/login.js"></script>
</body>
</html>

