<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.interview.loandesk.domain.LoanApplication" %>
<%@ page import="com.interview.loandesk.action.HomeAction" %>
<%@ page import="com.opensymphony.xwork2.ActionContext" %>
<%@ page import="org.springframework.web.util.HtmlUtils" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <title>Loan Desk</title>
    <style>
        body { font-family: sans-serif; margin: 2rem; }
        table { border-collapse: collapse; }
        td, th { border: 1px solid #999; padding: 0.4rem 0.8rem; text-align: left; }
    </style>
</head>
<body>
<jsp:include page="/WEB-INF/views/menu.jsp"/>
<h1>Loan applications</h1>
<s:if test="hasActionErrors()">
    <div style="background:#fdecea; border:1px solid #b00020; color:#7a0014; padding:0.6rem 1rem; margin-bottom:1rem;" role="alert">
        <s:iterator value="actionErrors"><div><s:property/></div></s:iterator>
    </div>
</s:if>
<s:form action="home" method="get" theme="simple">
    <s:textfield name="search"/>
    <s:submit value="Search"/>
</s:form>
<p>Results for: <s:property value="search"/></p>
<table>
    <tr>
        <th>Id</th>
        <th>Applicant</th>
        <th>Amount</th>
        <th>Months</th>
        <th>Status</th>
        <th>Total repayment</th>
        <th>Risk</th>
    </tr>
    <%
        HomeAction home = (HomeAction) ActionContext.getContext().getActionInvocation().getAction();
        List<LoanApplication> rows = home.getApplications();
        for (LoanApplication row : rows) {
    %>
    <tr>
        <td><%= row.getId() %></td>
        <td><%= HtmlUtils.htmlEscape(row.getApplicantName()) %></td>
        <td><%= row.getAmount() %></td>
        <td><%= row.getTermMonths() %></td>
        <td><%= HtmlUtils.htmlEscape(row.getStatus()) %></td>
        <td><%= home.getTotalRepayment(row) %></td>
        <td>
            <form action="riskCheck.action" method="post" style="margin:0">
                <input type="hidden" name="id" value="<%= row.getId() %>"/>
                <input type="submit" value="Check risk"/>
            </form>
        </td>
    </tr>
    <%
        }
    %>
</table>
<p>New applications: <s:property value="newCount"/></p>
</body>
</html>
