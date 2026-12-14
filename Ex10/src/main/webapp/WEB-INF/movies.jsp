<%@ include file="header.jspf" %>
<main>
    <div class="row">
        <h1>电影列表</h1>
        <form class="row" action="${base}/movies" method="post">
            <input name="q" placeholder="搜索片名或导演" aria-label="搜索片名或导演" value="<c:out value='${q}'/>">
            <button>搜索</button>
        </form>
    </div>
    <p><c:if test="${not empty q}">“<c:out value="${q}"/>” 的搜索结果　</c:if>共 ${movies.size()} 部电影</p>
    <table>
        <thead><tr><th>编号</th><th>电影名称</th><th>类型</th><th>导演</th><th>上映日期</th></tr></thead>
        <tbody>
        <c:forEach items="${movies}" var="film">
            <tr>
                <td><c:out value="${film.movieCode}"/></td>
                <td><strong><c:out value="${film.title}"/></strong></td>
                <td><c:out value="${categories[film.categoryId]}" default="未分类"/></td>
                <td><c:out value="${film.director}"/></td>
                <td>${film.dateReleased.toLocalDateTime().toLocalDate()}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</main>
</body></html>
