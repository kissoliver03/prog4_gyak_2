<%@tag language="java" dynamic-attributes="params" pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="f" uri="/WEB-INF/tlds/favourite.tld"%>

<html>
<head>
    <meta http-equiv="Content-Type" content="text/html" charset="UTF-8">
    <title>${params.get("title")}</title>
</head>
<body>
<h1>Welcome!</h1>
<div>
    <div>
        <a href="${pageContext.request.contextPath}/list">List phones</a>
    </div>
    <div>
        <a href="${pageContext.request.contextPath}/add">Add phones</a>
    </div>
</div>
<div>
    <jsp:doBody/>
</div>
<div>
    <f:favouriteTag/>
</div>
</body>
</html>