<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <title>Application</title>
    <style>
        body { font-family: sans-serif; margin: 2rem; }
        table { border-collapse: collapse; }
        td, th { border: 1px solid #999; padding: 0.4rem 0.8rem; text-align: left; }
    </style>
</head>
<body>
<jsp:include page="/WEB-INF/views/menu.jsp"/>
<s:if test="created">
    <div style="background:#e6f4ea; border:1px solid #2e7d32; color:#1b5e20; padding:0.6rem 1rem; margin-bottom:1rem;">
        Application created successfully.
    </div>
</s:if>
<h1>Application <s:property value="application.id"/></h1>
<table>
    <tr><th>Applicant</th><td><s:property value="application.applicantName"/></td></tr>
    <tr><th>Amount</th><td><s:property value="formattedAmount"/></td></tr>
    <tr><th>Months</th><td><s:property value="application.termMonths"/></td></tr>
    <tr><th>Status</th><td><s:property value="application.status"/></td></tr>
</table>
<h2>Monthly repayments</h2>
<table class="repayments" border="1" cellpadding="6" style="border-collapse: collapse; border: 1px solid #999;">
    <tr>
        <th>Month</th>
        <th>Repayment</th>
    </tr>
    <s:iterator value="repayments" status="row">
        <tr>
            <td><s:property value="#row.count"/></td>
            <td><s:property/></td>
        </tr>
    </s:iterator>
</table>
</body>
</html>
