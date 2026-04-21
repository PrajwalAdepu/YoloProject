<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>YOLO Object Detection System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🎯 YOLO Object Detection System</h1>
            <p>Real-time object detection using YOLO and machine learning</p>
        </div>
        
        <div class="content">
            <div class="intro-section">
                <h2>Welcome to the Object Detection System</h2>
                <p>Upload an image and our AI-powered system will detect and classify objects in real-time.</p>
            </div>

            <div class="action-buttons">
                <a href="${pageContext.request.contextPath}/detect" class="btn btn-primary">
                    Start Detection
                </a>
                <a href="${pageContext.request.contextPath}/home" class="btn btn-secondary">
                    View Results
                </a>
            </div>

            <div class="features">
                <h3>Features</h3>
                <ul>
                    <li>✓ Real-time object detection</li>
                    <li>✓ Multiple object classification</li>
                    <li>✓ Confidence scoring</li>
                    <li>✓ Result history tracking</li>
                    <li>✓ MySQL database integration</li>
                </ul>
            </div>
        </div>

        <div class="footer">
            <p>&copy; 2024 YOLO Object Detection System. All rights reserved.</p>
        </div>
    </div>
</body>
</html>
