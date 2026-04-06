<%@page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="d" tagdir="/WEB-INF/tags"%>

<d:navbar title="Add new phone">
    <c:choose>
        <c:when test="${phone == null}">
            <h2>Add new phone</h2>
            <div>
                <form method="post">
                    Manufacturer: <input type="text" name="manufacturer" placeholder="Manufacturer"><br>
                    Type: <input type="text" name="type" placeholder="Type"><br>
                    IMEI: <input type="text" name="imei" placeholder="IMEI"><br>
                    <input type="submit" value="Add new phone">
                </form>
            </div>
        </c:when>
        <c:otherwise>
            <h2>Update phone</h2>
            <div>
                <form method="post">
                    Manufacturer: <input type="text" name="manufacturer" value="${phone.manufacturer}"><br>
                    Type: <input type="text" name="type" value="${phone.type}"><br>
                    IMEI: <input type="text" name="imei" value="${phone.imei}"><br>
                    <input type="submit" value="Update phone">
                </form>
        </c:otherwise>
    </c:choose>
</d:navbar>