<%@ include file="header.jspf" %>
<form class="panel" action="${base}/login" method="post">
    <h1>用户登录</h1>
    <c:if test="${param.from == 'addMovie'}">
        <p>请先登录，登录后将返回“添加电影”页面。</p>
        <input type="hidden" name="from" value="addMovie">
    </c:if>
    <c:if test="${not empty error}"><p class="error">${error}</p></c:if>
    <label>用户名<input name="username" required autocomplete="username"></label>
    <label>密码<input name="password" type="password" required autocomplete="current-password"></label>
    <button>登录</button>
</form>
</body></html>
