<%@page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="d" tagdir="/WEB-INF/tags"%>

<d:navbar title="List of phones">
<h1>List of phones</h1>
<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Manufacturer</th>
        <th>Type</th>
        <th>IMEI</th>
        <th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${phoneList}" var="phone">
        <tr>
            <td>
                <c:out value="${phone.id}"/>
            </td>
            <td>
                <c:out value="${phone.manufacturer}"/>
            </td>
            <td>
                <c:out value="${phone.type}"/>
            </td>
            <td>
                <c:out value="${phone.imei}"/>
            </td>
            <td>
                <form method="post" action="${pageContext.request.contextPath}/delete">
                    <input type="hidden" name="deleteid" id="deleteid" value="${phone.id}"/>
                    <input type="submit" value="DELETE"/>
                </form>
                <form method="post">
                    <input type="hidden" name="favouriteid" id="favouriteid" value="${phone.id}"/>
                    <input type="submit" value="FAVOURITE"/>
                </form>
                <form method="get" action="${pageContext.request.contextPath}/add">
                    <input type="hidden" name="updateid" id="updateid" value="${phone.id}"/>
                    <input type="submit" value="UPDATE"/>
                </form>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</d:navbar>