<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <title>Something went wrong</title>
    <style>
        body { font-family: sans-serif; margin: 2rem; }
        .alert-error { background: #fdecea; border: 1px solid #b00020; color: #7a0014; padding: 0.6rem 1rem; }
    </style>
</head>
<body>
<jsp:include page="/WEB-INF/views/menu.jsp"/>
<h1>Something went wrong</h1>
<div class="alert-error" role="alert">
    <s:if test="hasActionErrors()">
        <s:iterator value="actionErrors"><div><s:property/></div></s:iterator>
    </s:if>
    <s:else>
        We could not complete your request. Please try again, or go back to the list of applications.
    </s:else>
</div>
</body>
</html>
