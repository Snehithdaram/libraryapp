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

        .container { max-width: 680px; margin: 2.5rem auto; padding: 0 1.5rem; }
        .card { background: #fff; border-radius: 12px; box-shadow: 0 4px 16px rgba(0,0,0,.1); padding: 2.5rem; }
        h1 { font-size: 1.5rem; color: #1a365d; margin-bottom: 1.8rem; border-bottom: 2px solid #bee3f8; padding-bottom: .75rem; }

        .form-group { margin-bottom: 1.3rem; }
        label { display: block; font-size: .9rem; font-weight: 600; color: #4a5568; margin-bottom: .35rem; }
        input[type=text], input[type=number], select, textarea {
            width: 100%; padding: .6rem .85rem; border: 1px solid #cbd5e0; border-radius: 6px;
            font-size: .95rem; transition: border-color .2s, box-shadow .2s; outline: none; color: #2d3748;
        }
        input:focus, select:focus, textarea:focus { border-color: #3182ce; box-shadow: 0 0 0 3px rgba(49,130,206,.15); }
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
        <h1>📖 ${formTitle}</h1>

        <c:if test="${not empty errorMsg}">
            <div class="alert-error">⚠️ ${errorMsg}</div>
        </c:if>

        <form:form method="post" action="${pageContext.request.contextPath}${action}" modelAttribute="book">

            <div class="form-group">
                <label for="title">Title *</label>
                <form:input path="title" id="title" placeholder="e.g. The Great Gatsby"/>
                <form:errors path="title" cssClass="error"/>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="genre">Genre *</label>
                    <form:input path="genre" id="genre" placeholder="e.g. Fiction"/>
                    <form:errors path="genre" cssClass="error"/>
                </div>
                <div class="form-group">
                    <label for="publicationYear">Publication Year</label>
                    <form:input path="publicationYear" id="publicationYear" type="number" placeholder="e.g. 2001"/>
                    <form:errors path="publicationYear" cssClass="error"/>
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="isbn">ISBN</label>
                    <form:input path="isbn" id="isbn" placeholder="e.g. 978-0000000000"/>
                    <form:errors path="isbn" cssClass="error"/>
                </div>
                <div class="form-group">
                    <label for="price">Price ($)</label>
                    <form:input path="price" id="price" type="number" placeholder="e.g. 12.99"/>
                    <form:errors path="price" cssClass="error"/>
                </div>
            </div>

            <div class="form-group">
                <label for="authorId">Author *</label>
                <select name="authorId" id="authorId" required>
                    <option value="">-- Select an Author --</option>
                    <c:forEach var="a" items="${authors}">
                        <option value="${a.id}"
                            <c:if test="${a.id == selectedAuthorId}">selected</c:if>
                        >${a.name} (${a.nationality})</option>
                    </c:forEach>
                </select>
            </div>

            <div class="btn-row">
                <button type="submit" class="btn btn-primary">💾 Save Book</button>
                <a href="${pageContext.request.contextPath}/books" class="btn btn-outline">✖ Cancel</a>
            </div>

        </form:form>
    </div>
</div>
</body>
</html>
