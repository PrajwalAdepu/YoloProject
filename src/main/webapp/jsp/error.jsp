<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error - Object Detection System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>⚠️ Error</h1>
            <a href="${pageContext.request.contextPath}/" class="btn btn-home">Home</a>
        </div>

        <div class="content">
            <div class="error-section">
                <h2>Something went wrong!</h2>
                <p>
                    <strong>Status Code:</strong> <%= request.getAttribute("javax.servlet.error.status_code") %>
                </p>
                <p>
                    <strong>Message:</strong> <%= request.getAttribute("javax.servlet.error.message") %>
                </p>
                <p>
                    <strong>Request URI:</strong> <%= request.getAttribute("javax.servlet.error.request_uri") %>
                </p>
                
                <div class="action-buttons">
                    <a href="${pageContext.request.contextPath}/" class="btn btn-primary">Go to Home</a>
                    <a href="javascript:history.back()" class="btn btn-secondary">Go Back</a>
                </div>
            </div>
        </div>

        <div class="footer">
            <p>&copy; 2024 YOLO Object Detection System</p>
        </div>
    </div>
</body>
</html>
