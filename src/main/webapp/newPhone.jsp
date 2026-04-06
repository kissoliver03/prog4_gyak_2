<%@page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="d" tagdir="/WEB-INF/tags"%>

<d:navbar title="Add new phone">
<h2>Add new phone</h2>
    <div>
        <form method="post">
            Manufacturer: <input type="text" name="manufacturer" placeholder="Manufacturer">
            Type: <input type="text" name="type" placeholder="Type">
            IMEI: <input type="text" name="imei" placeholder="IMEI">
            <input type="submit" value="Add new phone">
        </form>
    </div>
</d:navbar>