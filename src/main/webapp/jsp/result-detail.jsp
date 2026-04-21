<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Detection Results - Object Detection System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>📊 Detection Result Details</h1>
            <a href="${pageContext.request.contextPath}/" class="btn btn-home">Home</a>
            <a href="${pageContext.request.contextPath}/home" class="btn btn-secondary">Results List</a>
        </div>

        <div class="content">
            <% 
                Object resultObj = request.getAttribute("result");
                if (resultObj != null) {
                    com.objectdetection.model.DetectionResult result = 
                        (com.objectdetection.model.DetectionResult) resultObj;
            %>
            
            <div class="result-detail">
                <div class="result-image">
                    <h3>Original Image</h3>
                    <img src="${pageContext.request.contextPath}/<%= result.getImagePath() %>" 
                         alt="Detection Image" style="max-width: 100%; border: 1px solid #ddd;">
                </div>

                <div class="result-info">
                    <h3>Detection Information</h3>
                    <table class="info-table">
                        <tr>
                            <td><strong>Result ID:</strong></td>
                            <td><%= result.getId() %></td>
                        </tr>
                        <tr>
                            <td><strong>Status:</strong></td>
                            <td><span class="status <%= result.getStatus() %>"><%= result.getStatus() %></span></td>
                        </tr>
                        <tr>
                            <td><strong>Objects Detected:</strong></td>
                            <td><%= result.getObjectsDetected() %></td>
                        </tr>
                        <tr>
                            <td><strong>Detection Count:</strong></td>
                            <td><%= result.getDetectionCount() %></td>
                        </tr>
                        <tr>
                            <td><strong>Confidence Score:</strong></td>
                            <td><%= String.format("%.2f%%", result.getConfidence() * 100) %></td>
                        </tr>
                        <tr>
                            <td><strong>Date:</strong></td>
                            <td><%= result.getCreatedDate() %></td>
                        </tr>
                    </table>

                    <div class="action-buttons">
                        <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">Back to Results</a>
                    </div>
                </div>
            </div>

            <% 
                } else { 
            %>
            <div class="error">
                <p>Result not found. Please go back and try again.</p>
                <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">Back to Results</a>
            </div>
            <% } %>
        </div>

        <div class="footer">
            <p>&copy; 2024 YOLO Object Detection System</p>
        </div>
    </div>
</body>
</html>
