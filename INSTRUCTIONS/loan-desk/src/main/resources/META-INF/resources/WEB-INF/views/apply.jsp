<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <title>New application</title>
    <style>
        body { font-family: sans-serif; margin: 2rem; }
        ul.errorMessage { display: inline; margin: 0 0 0 0.5rem; padding: 0; }
        ul.errorMessage li { display: inline; list-style: none; color: #b00020; }
        .alert-error { background: #fdecea; border: 1px solid #b00020; color: #7a0014; padding: 0.6rem 1rem; margin-bottom: 1rem; }
        table.form th { text-align: left; padding: 0.5rem 1rem 0.5rem 0; white-space: nowrap; font-weight: normal; }
        table.form td { padding: 0.5rem 0; }
        table.form input[type=text], table.form input[type=number] { width: 18rem; padding: 0.3rem; }
    </style>
</head>
<body>
<jsp:include page="/WEB-INF/views/menu.jsp"/>
<h1>New application</h1>
<s:if test="hasActionErrors()">
    <div class="alert-error" role="alert">
        <s:iterator value="actionErrors"><div><s:property/></div></s:iterator>
    </div>
</s:if>
<s:form action="saveApplication" method="post" theme="simple">
    <table class="form">
        <tr>
            <th><label for="applicantName">Applicant name</label></th>
            <td>
                <s:textfield id="applicantName" name="applicantName" maxlength="100" required="true"/>
                <s:fielderror fieldName="applicantName"/>
            </td>
        </tr>
        <tr>
            <th><label for="amount">Amount</label></th>
            <td>
                <s:textfield id="amount" name="amount" type="number" min="0.01" max="9999999999.99" step="0.01" required="true"/>
                <s:fielderror fieldName="amount"/>
            </td>
        </tr>
        <tr>
            <th><label for="termMonths">Term in months (1 to 72)</label></th>
            <td>
                <s:textfield id="termMonths" name="termMonths" type="number" min="1" max="72" step="1" required="true"/>
                <s:fielderror fieldName="termMonths"/>
            </td>
        </tr>
        <tr>
            <th></th>
            <td><s:submit value="Apply"/></td>
        </tr>
    </table>
</s:form>
<script>
    (function () {
        var term = document.getElementsByName('termMonths')[0];
        var amount = document.getElementsByName('amount')[0];
        function check() {
            var t = Number(term.value);
            term.setCustomValidity(term.value === '' || !Number.isInteger(t) || t < 1 || t > 72
                ? 'Term must be a whole number between 1 and 72 months' : '');
            amount.setCustomValidity(amount.value !== '' && Number(amount.value) <= 0
                ? 'Amount must be greater than zero' : '');
        }
        term.addEventListener('input', check);
        amount.addEventListener('input', check);
        check();
    })();
</script>
</body>
</html>
