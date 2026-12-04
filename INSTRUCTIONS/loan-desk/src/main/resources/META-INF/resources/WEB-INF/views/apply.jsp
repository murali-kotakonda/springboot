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
        p { margin: 1rem 0; }
    </style>
</head>
<body>
<jsp:include page="/WEB-INF/views/menu.jsp"/>
<h1>New application</h1>
<s:form action="saveApplication" method="post" theme="simple">
    <p>
        <label>Applicant name <s:textfield name="applicantName" maxlength="100" required="true"/></label>
        <s:fielderror fieldName="applicantName"/>
    </p>
    <p>
        <label>Amount <s:textfield name="amount" type="number" min="0.01" max="9999999999.99" step="0.01" required="true"/></label>
        <s:fielderror fieldName="amount"/>
    </p>
    <p>
        <label>Term in months (1 to 72) <s:textfield name="termMonths" type="number" min="1" max="72" step="1" required="true"/></label>
        <s:fielderror fieldName="termMonths"/>
    </p>
    <s:submit value="Apply"/>
</s:form>
<script>
    (function () {
        var term = document.getElementById('apply_termMonths') || document.getElementsByName('termMonths')[0];
        var amount = document.getElementById('apply_amount') || document.getElementsByName('amount')[0];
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
