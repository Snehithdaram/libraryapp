<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"    uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Library – ${formTitle}</title>
    <style>
        *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', Arial, sans-serif; background: #f0f4f8; color: #2d3748; min-height: 100vh; }
        nav { background: linear-gradient(135deg, #1a365d 0%, #2b6cb0 100%); color: #fff; padding: 0 2rem; display: flex; align-items: center; justify-content: space-between; height: 60px; box-shadow: 0 2px 8px rgba(0,0,0,.25); }
        nav .brand { font-size: 1.3rem; font-weight: 700; }
        nav a { color: rgba(255,255,255,.85); text-decoration: none; padding: .4rem .9rem; border-radius: 4px; transition: background .2s; font-size: .95rem; }
        nav a:hover { background: rgba(255,255,255,.18); color: #fff; }
        nav .nav-links { display: flex; gap: .4rem; }

        .container { max-width: 660px; margin: 2.5rem auto; padding: 0 1.5rem; }
        .card { background: #fff; border-radius: 12px; box-shadow: 0 4px 16px rgba(0,0,0,.1); padding: 2.5rem; }
        h1 { font-size: 1.5rem; color: #1a365d; margin-bottom: 1.8rem; border-bottom: 2px solid #bee3f8; padding-bottom: .75rem; }

        .form-group { margin-bottom: 1.3rem; }
        label { display: block; font-size: .9rem; font-weight: 600; color: #4a5568; margin-bottom: .35rem; }
        input[type=text], input[type=number], textarea {
            width: 100%; padding: .6rem .85rem; border: 1px solid #cbd5e0; border-radius: 6px;
            font-size: .95rem; transition: border-color .2s, box-shadow .2s; outline: none; color: #2d3748;
        }
        input:focus, textarea:focus { border-color: #3182ce; box-shadow: 0 0 0 3px rgba(49,130,206,.15); }
        textarea { resize: vertical; min-height: 100px; }
        .error { color: #e53e3e; font-size: .82rem; margin-top: .3rem; }
        .alert-error { background: #fed7d7; color: #9b2c2c; border-left: 4px solid #e53e3e; padding: .85rem 1.2rem; border-radius: 6px; margin-bottom: 1.2rem; font-size: .93rem; }

        .form-row { display: grid; grid-template-columns: 1fr 1fr; gap: 1.2rem; }
        .btn-row { display: flex; gap: .8rem; margin-top: 1.8rem; }
        .btn { display: inline-flex; align-items: center; gap: .4rem; padding: .6rem 1.3rem; border: none; border-radius: 6px; font-size: .95rem; cursor: pointer; text-decoration: none; transition: opacity .2s; font-weight: 600; }
        .btn:hover { opacity: .86; }
        .btn-primary { background: #3182ce; color: #fff; }
        .btn-outline { background: transparent; border: 1px solid #a0aec0; color: #4a5568; }
    </style>
</head>
<body>
<nav>
    <div class="brand">📚 Library Manager</div>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/books">Books</a>
        <a href="${pageContext.request.contextPath}/authors">Authors</a>
    </div>
</nav>

<div class="container">
    <div class="card">
        <h1>✍️ ${formTitle}</h1>

        <c:if test="${not empty errorMsg}">
            <div class="alert-error">⚠️ ${errorMsg}</div>
        </c:if>

        <form:form method="post" action="${pageContext.request.contextPath}${action}" modelAttribute="author">

            <div class="form-group">
                <label for="name">Full Name *</label>
                <form:input path="name" id="name" placeholder="e.g. Ernest Hemingway"/>
                <form:errors path="name" cssClass="error"/>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="nationality">Nationality *</label>
                    <form:input path="nationality" id="nationality" placeholder="e.g. American"/>
                    <form:errors path="nationality" cssClass="error"/>
                </div>
                <div class="form-group">
                    <label for="birthYear">Birth Year</label>
                    <form:input path="birthYear" id="birthYear" type="number" placeholder="e.g. 1899"/>
                    <form:errors path="birthYear" cssClass="error"/>
                </div>
            </div>

            <div class="form-group">
                <label for="biography">Biography</label>
                <form:textarea path="biography" id="biography" placeholder="Short biography…"/>
                <form:errors path="biography" cssClass="error"/>
            </div>

            <div class="btn-row">
                <button type="submit" class="btn btn-primary">💾 Save Author</button>
                <a href="${pageContext.request.contextPath}/authors" class="btn btn-outline">✖ Cancel</a>
            </div>

        </form:form>
    </div>
</div>
</body>
</html>
