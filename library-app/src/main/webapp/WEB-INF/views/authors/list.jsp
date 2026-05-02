<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Library – Authors</title>
    <style>
        *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', Arial, sans-serif; background: #f0f4f8; color: #2d3748; min-height: 100vh; }
        nav { background: linear-gradient(135deg, #1a365d 0%, #2b6cb0 100%); color: #fff; padding: 0 2rem; display: flex; align-items: center; justify-content: space-between; height: 60px; box-shadow: 0 2px 8px rgba(0,0,0,.25); }
        nav .brand { font-size: 1.3rem; font-weight: 700; }
        nav a { color: rgba(255,255,255,.85); text-decoration: none; padding: .4rem .9rem; border-radius: 4px; transition: background .2s; font-size: .95rem; }
        nav a:hover, nav a.active { background: rgba(255,255,255,.18); color: #fff; }
        nav .nav-links { display: flex; gap: .4rem; }

        .container { max-width: 1100px; margin: 2rem auto; padding: 0 1.5rem; }
        .alert { padding: .85rem 1.2rem; border-radius: 6px; margin-bottom: 1.5rem; font-size: .95rem; }
        .alert-success { background: #c6f6d5; color: #276749; border-left: 4px solid #38a169; }
        .alert-error   { background: #fed7d7; color: #9b2c2c; border-left: 4px solid #e53e3e; }

        .page-header { display: flex; align-items: center; justify-content: space-between; margin-bottom: 1.5rem; }
        .page-header h1 { font-size: 1.7rem; color: #1a365d; }

        .btn { display: inline-flex; align-items: center; gap: .4rem; padding: .5rem 1.1rem; border: none; border-radius: 5px; font-size: .9rem; cursor: pointer; text-decoration: none; transition: opacity .2s; font-weight: 500; }
        .btn:hover { opacity: .86; }
        .btn-success { background: #38a169; color: #fff; }
        .btn-warning { background: #dd6b20; color: #fff; }
        .btn-danger  { background: #e53e3e; color: #fff; }
        .btn-sm      { padding: .3rem .7rem; font-size: .82rem; }

        /* Author cards grid */
        .authors-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(300px, 1fr)); gap: 1.2rem; }
        .author-card { background: #fff; border-radius: 10px; box-shadow: 0 2px 8px rgba(0,0,0,.08); padding: 1.4rem; transition: transform .2s, box-shadow .2s; }
        .author-card:hover { transform: translateY(-3px); box-shadow: 0 6px 18px rgba(0,0,0,.12); }
        .author-card .avatar { width: 50px; height: 50px; border-radius: 50%; background: linear-gradient(135deg, #3182ce, #805ad5); display: flex; align-items: center; justify-content: center; color: #fff; font-size: 1.2rem; font-weight: 700; margin-bottom: .9rem; }
        .author-card h3 { font-size: 1.05rem; color: #1a365d; margin-bottom: .3rem; }
        .author-card .meta { font-size: .84rem; color: #718096; margin-bottom: .6rem; }
        .author-card .bio { font-size: .87rem; color: #4a5568; line-height: 1.5; display: -webkit-box; -webkit-line-clamp: 3; -webkit-box-orient: vertical; overflow: hidden; margin-bottom: 1rem; }
        .badge { display: inline-block; padding: .2rem .65rem; border-radius: 20px; font-size: .78rem; font-weight: 600; }
        .badge-blue { background: #bee3f8; color: #2b6cb0; }
        .actions { display: flex; gap: .4rem; margin-top: .8rem; }
        .empty-msg { text-align: center; color: #a0aec0; padding: 3rem; }
    </style>
</head>
<body>
<nav>
    <div class="brand">📚 Library Manager</div>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/books">Books</a>
        <a href="${pageContext.request.contextPath}/authors" class="active">Authors</a>
    </div>
</nav>

<div class="container">
    <c:if test="${not empty successMsg}">
        <div class="alert alert-success">✅ ${successMsg}</div>
    </c:if>
    <c:if test="${not empty errorMsg}">
        <div class="alert alert-error">⚠️ ${errorMsg}</div>
    </c:if>

    <div class="page-header">
        <h1>✍️ Authors</h1>
        <a href="${pageContext.request.contextPath}/authors/new" class="btn btn-success">+ Add Author</a>
    </div>

    <c:choose>
        <c:when test="${empty authors}">
            <div class="empty-msg">No authors yet. <a href="${pageContext.request.contextPath}/authors/new">Add one!</a></div>
        </c:when>
        <c:otherwise>
            <div class="authors-grid">
                <c:forEach var="a" items="${authors}">
                    <div class="author-card">
                        <div class="avatar">${a.name.substring(0,1)}</div>
                        <h3>${a.name}</h3>
                        <div class="meta">
                            <span class="badge badge-blue">${a.nationality}</span>
                            <c:if test="${not empty a.birthYear}"> · b. ${a.birthYear}</c:if>
                        </div>
                        <c:if test="${not empty a.biography}">
                            <p class="bio">${a.biography}</p>
                        </c:if>
                        <div class="actions">
                            <a href="${pageContext.request.contextPath}/authors/${a.id}/edit" class="btn btn-warning btn-sm">✏ Edit</a>
                            <form method="post" action="${pageContext.request.contextPath}/authors/${a.id}/delete"
                                  onsubmit="return confirm('Delete author and all their books?')">
                                <button type="submit" class="btn btn-danger btn-sm">🗑 Delete</button>
                            </form>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
