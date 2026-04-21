<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Home - Object Detection System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🏠 Detection Results</h1>
            <a href="${pageContext.request.contextPath}/" class="btn btn-home">Home</a>
            <a href="${pageContext.request.contextPath}/detect" class="btn btn-primary">New Detection</a>
        </div>

        <div class="content">
            <h2>All Detection Results (${resultCount})</h2>

            <c:if test="${resultCount > 0}">
                <table class="results-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Image</th>
                            <th>Objects Detected</th>
                            <th>Count</th>
                            <th>Confidence</th>
                            <th>Status</th>
                            <th>Date</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="result" items="${results}">
                            <tr>
                                <td>${result.id}</td>
                                <td><a href="${pageContext.request.contextPath}/${result.imagePath}" target="_blank">View</a></td>
                                <td>${result.objectsDetected}</td>
                                <td>${result.detectionCount}</td>
                                <td>${result.confidence}</td>
                                <td><span class="status ${result.status}">${result.status}</span></td>
                                <td>${result.createdDate}</td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/results?id=${result.id}" class="btn btn-small">Details</a>
                                    <form method="POST" style="display:inline;" onsubmit="return confirm('Delete this result?');">
                                        <input type="hidden" name="action" value="delete">
                                        <input type="hidden" name="id" value="${result.id}">
                                        <button type="submit" class="btn btn-small btn-danger">Delete</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:if>

            <c:if test="${resultCount == 0}">
                <div class="no-results">
                    <p>No detection results yet. <a href="${pageContext.request.contextPath}/detect">Start a detection</a></p>
                </div>
            </c:if>
        </div>

        <div class="footer">
            <p>&copy; 2024 YOLO Object Detection System</p>
        </div>
    </div>
</body>
</html>
