<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Library – Books</title>
    <style>
        /* ── Reset & base ── */
        *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', Arial, sans-serif; background: #f0f4f8; color: #2d3748; min-height: 100vh; }

        /* ── Nav ── */
        nav { background: linear-gradient(135deg, #1a365d 0%, #2b6cb0 100%); color: #fff; padding: 0 2rem; display: flex; align-items: center; justify-content: space-between; height: 60px; box-shadow: 0 2px 8px rgba(0,0,0,.25); }
        nav .brand { font-size: 1.3rem; font-weight: 700; letter-spacing: .5px; }
        nav a { color: rgba(255,255,255,.85); text-decoration: none; padding: .4rem .9rem; border-radius: 4px; transition: background .2s; font-size: .95rem; }
        nav a:hover, nav a.active { background: rgba(255,255,255,.18); color: #fff; }
        nav .nav-links { display: flex; gap: .4rem; }

        /* ── Page container ── */
        .container { max-width: 1200px; margin: 2rem auto; padding: 0 1.5rem; }

        /* ── Flash messages ── */
        .alert { padding: .85rem 1.2rem; border-radius: 6px; margin-bottom: 1.5rem; font-size: .95rem; }
        .alert-success { background: #c6f6d5; color: #276749; border-left: 4px solid #38a169; }
        .alert-error   { background: #fed7d7; color: #9b2c2c; border-left: 4px solid #e53e3e; }

        /* ── Page header ── */
        .page-header { display: flex; align-items: center; justify-content: space-between; margin-bottom: 1.5rem; flex-wrap: wrap; gap: 1rem; }
        .page-header h1 { font-size: 1.7rem; color: #1a365d; }

        /* ── Filter form ── */
        .filter-bar { display: flex; gap: .6rem; align-items: center; flex-wrap: wrap; }
        .filter-bar input { padding: .45rem .8rem; border: 1px solid #cbd5e0; border-radius: 5px; font-size: .9rem; width: 200px; }
        .btn { display: inline-flex; align-items: center; gap: .4rem; padding: .5rem 1.1rem; border: none; border-radius: 5px; font-size: .9rem; cursor: pointer; text-decoration: none; transition: opacity .2s, transform .1s; font-weight: 500; }
        .btn:hover { opacity: .88; transform: translateY(-1px); }
        .btn-primary  { background: #3182ce; color: #fff; }
        .btn-success  { background: #38a169; color: #fff; }
        .btn-warning  { background: #dd6b20; color: #fff; }
        .btn-danger   { background: #e53e3e; color: #fff; }
        .btn-sm       { padding: .3rem .7rem; font-size: .82rem; }
        .btn-outline  { background: transparent; border: 1px solid #a0aec0; color: #4a5568; }

        /* ── Stats strip ── */
        .stats { display: flex; gap: 1rem; margin-bottom: 1.5rem; flex-wrap: wrap; }
        .stat-card { background: #fff; border-radius: 8px; padding: .75rem 1.25rem; box-shadow: 0 1px 4px rgba(0,0,0,.08); flex: 1; min-width: 140px; text-align: center; }
        .stat-card .num  { font-size: 1.7rem; font-weight: 700; color: #3182ce; }
        .stat-card .lbl  { font-size: .8rem; color: #718096; margin-top: 2px; }

        /* ── Table card ── */
        .card { background: #fff; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,.07); overflow: hidden; }
        table { width: 100%; border-collapse: collapse; }
        thead th { background: #2b6cb0; color: #fff; padding: .85rem 1rem; text-align: left; font-size: .88rem; font-weight: 600; letter-spacing: .3px; white-space: nowrap; }
        tbody tr { border-bottom: 1px solid #e2e8f0; transition: background .15s; }
        tbody tr:hover { background: #ebf4ff; }
        tbody td { padding: .75rem 1rem; font-size: .92rem; vertical-align: middle; }
        .badge { display: inline-block; padding: .2rem .65rem; border-radius: 20px; font-size: .78rem; font-weight: 600; }
        .badge-blue   { background: #bee3f8; color: #2b6cb0; }
        .badge-green  { background: #c6f6d5; color: #276749; }
        .badge-purple { background: #e9d8fd; color: #6b46c1; }
        .badge-orange { background: #feebc8; color: #c05621; }
        .actions { display: flex; gap: .4rem; }
        .empty-msg { padding: 3rem; text-align: center; color: #a0aec0; font-size: 1rem; }
    </style>
</head>
<body>
<nav>
    <div class="brand">📚 Library Manager</div>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/books" class="active">Books</a>
        <a href="${pageContext.request.contextPath}/authors">Authors</a>
    </div>
</nav>

<div class="container">

    <!-- Flash messages -->
    <c:if test="${not empty successMsg}">
        <div class="alert alert-success">✅ ${successMsg}</div>
    </c:if>
    <c:if test="${not empty errorMsg}">
        <div class="alert alert-error">⚠️ ${errorMsg}</div>
    </c:if>

    <!-- Header -->
    <div class="page-header">
        <h1>📖 All Books</h1>
        <div style="display:flex;gap:.6rem;flex-wrap:wrap;align-items:center;">
            <form method="get" action="${pageContext.request.contextPath}/books" class="filter-bar">
                <input type="text" name="genre" placeholder="Filter by genre…" value="${filterGenre}">
                <button type="submit" class="btn btn-primary btn-sm">Filter</button>
                <c:if test="${not empty filterGenre}">
                    <a href="${pageContext.request.contextPath}/books" class="btn btn-outline btn-sm">Clear</a>
                </c:if>
            </form>
            <a href="${pageContext.request.contextPath}/books/new" class="btn btn-success">+ Add Book</a>
        </div>
    </div>

    <!-- Stats -->
    <div class="stats">
        <div class="stat-card"><div class="num">${books.size()}</div><div class="lbl">Books shown</div></div>
    </div>

    <!-- Table -->
    <div class="card">
        <c:choose>
            <c:when test="${empty books}">
                <div class="empty-msg">No books found. <a href="${pageContext.request.contextPath}/books/new">Add one?</a></div>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Title</th>
                            <th>Author</th>
                            <th>Nationality</th>
                            <th>Genre</th>
                            <th>Year</th>
                            <th>Price</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="b" items="${books}" varStatus="s">
                            <tr>
                                <td>${s.count}</td>
                                <td><strong>${b.bookTitle}</strong></td>
                                <td>${b.authorName}</td>
                                <td><span class="badge badge-blue">${b.nationality}</span></td>
                                <td>
                                    <c:choose>
                                        <c:when test="${b.genre eq 'Dystopian Fiction'}"><span class="badge badge-purple">${b.genre}</span></c:when>
                                        <c:when test="${b.genre eq 'Fantasy'}"><span class="badge badge-green">${b.genre}</span></c:when>
                                        <c:when test="${b.genre eq 'Magical Realism'}"><span class="badge badge-orange">${b.genre}</span></c:when>
                                        <c:otherwise><span class="badge badge-blue">${b.genre}</span></c:otherwise>
                                    </c:choose>
                                </td>
                                <td>${b.publicationYear}</td>
                                <td>
                                    <c:if test="${not empty b.price}">
                                        $<fmt:formatNumber value="${b.price}" minFractionDigits="2" maxFractionDigits="2"/>
                                    </c:if>
                                </td>
                                <td>
                                    <div class="actions">
                                        <a href="${pageContext.request.contextPath}/books/${b.bookId}/edit" class="btn btn-warning btn-sm">✏ Edit</a>
                                        <form method="post" action="${pageContext.request.contextPath}/books/${b.bookId}/delete"
                                              onsubmit="return confirm('Delete this book?')">
                                            <button type="submit" class="btn btn-danger btn-sm">🗑 Del</button>
                                        </form>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>
</div>
</body>
</html>
