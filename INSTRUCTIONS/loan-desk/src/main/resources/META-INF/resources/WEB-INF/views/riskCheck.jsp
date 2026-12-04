<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <title>Risk check</title>
</head>
<body>
<jsp:include page="/WEB-INF/views/menu.jsp"/>
<h1>Risk check for application <s:property value="application.id"/></h1>
<table border="1" cellpadding="6">
    <tr>
        <th>Applicant</th>
        <td><s:property value="application.applicantName"/></td>
    </tr>
    <tr>
        <th>Amount</th>
        <td><s:property value="formattedAmount"/></td>
    </tr>
    <tr>
        <th>Annual rate</th>
        <td>
            <s:if test="annualRatePercent != null"><s:property value="annualRatePercent"/>%</s:if>
            <s:else><s:property value="rateError"/></s:else>
        </td>
    </tr>
    <tr>
        <th>Risk score</th>
        <td>
            <s:if test="riskScore != null"><s:property value="riskScore"/></s:if>
            <s:else><s:property value="riskError"/></s:else>
        </td>
    </tr>
</table>
<p><a href="home.action">Back</a></p>
</body>
</html>
