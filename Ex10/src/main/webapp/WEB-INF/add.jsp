<%@ include file="header.jspf" %>
<form class="panel" action="${base}/addMovie" method="post">
    <h1>添加电影</h1>
    <c:if test="${not empty error}"><p class="error">${error}</p></c:if>
    <label>电影编号<input name="code" required maxlength="30"></label>
    <label>电影名称<input name="title" required maxlength="100"></label>
    <label>类型<select name="category" required>
        <c:forEach var="c" items="${categories}">
            <option value="${c.id}"><c:out value="${c.name}"/></option>
        </c:forEach>
    </select></label>
    <label>导演<input name="director" required maxlength="100"></label>
    <label>上映日期<input name="date" type="date" required></label>
    <button>保存电影</button>
</form>
</body></html>
