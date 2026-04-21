<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Upload Image - Object Detection</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        body {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            padding: 30px 20px;
        }
        .detection-container {
            max-width: 800px;
            margin: 0 auto;
        }
        .card {
            border: none;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
            overflow: hidden;
        }
        .card-header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 30px 20px;
            text-align: center;
        }
        .card-header h1 {
            margin: 0;
            font-size: 28px;
            font-weight: bold;
        }
        .card-header p {
            margin: 10px 0 0 0;
            opacity: 0.9;
            font-size: 14px;
        }
        .upload-area {
            border: 3px dashed #667eea;
            border-radius: 10px;
            padding: 40px 20px;
            text-align: center;
            cursor: pointer;
            transition: all 0.3s;
            background-color: #f8f9ff;
        }
        .upload-area:hover {
            background-color: #f0f3ff;
            border-color: #764ba2;
        }
        .upload-area.dragover {
            background-color: #e8ebff;
            border-color: #667eea;
            transform: scale(1.02);
        }
        .upload-icon {
            font-size: 48px;
            color: #667eea;
            margin-bottom: 15px;
        }
        .upload-text {
            color: #333;
            font-weight: 500;
            margin-bottom: 10px;
        }
        .upload-subtext {
            color: #666;
            font-size: 14px;
            margin-bottom: 0;
        }
        .form-control::file-selector-button {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border: none;
            padding: 10px 20px;
            color: white;
            cursor: pointer;
            border-radius: 5px;
            font-weight: bold;
        }
        .form-control::file-selector-button:hover {
            opacity: 0.9;
        }
        #imagePreview {
            max-width: 100%;
            max-height: 300px;
            border-radius: 10px;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
        }
        .preview-section {
            display: none;
            margin-top: 20px;
        }
        .preview-section.show {
            display: block;
        }
        .btn-detect {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border: none;
            padding: 12px 30px;
            font-weight: bold;
            margin-top: 20px;
        }
        .btn-detect:hover {
            background: linear-gradient(135deg, #764ba2 0%, #667eea 100%);
            color: white;
        }
        .btn-back {
            background-color: #f0f3ff;
            color: #667eea;
            border: none;
            padding: 10px 20px;
            font-weight: bold;
            margin-top: 10px;
        }
        .btn-back:hover {
            background-color: #e8ebff;
        }
        .spinner-overlay {
            display: none;
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: rgba(0, 0, 0, 0.5);
            z-index: 9999;
            justify-content: center;
            align-items: center;
        }
        .spinner-overlay.show {
            display: flex;
        }
        .alert {
            border-radius: 10px;
            margin-top: 20px;
            border: none;
        }
        .instructions {
            background-color: #f8f9fa;
            padding: 20px;
            border-radius: 10px;
            margin-top: 20px;
        }
        .instructions h4 {
            color: #333;
            font-weight: bold;
            margin-bottom: 15px;
        }
        .instructions ol {
            margin-bottom: 0;
        }
        .instructions li {
            margin-bottom: 8px;
            color: #666;
        }
    </style>
</head>
<body>
    <div class="detection-container">
        <div class="card">
            <div class="card-header">
                <h1><i class="bi bi-camera"></i> Object Detection</h1>
                <p>Upload an image and detect objects in real-time</p>
            </div>

            <div class="card-body p-4">
                <form id="detectionForm" enctype="multipart/form-data">
                    <!-- Drag & Drop Upload Area -->
                    <div class="upload-area" id="uploadArea">
                        <div class="upload-icon">
                            <i class="bi bi-cloud-arrow-up"></i>
                        </div>
                        <p class="upload-text">Drag and drop your image here</p>
                        <p class="upload-subtext">or click to browse</p>
                        <input type="file" id="imageFile" name="file" accept="image/jpeg,image/png,image/gif,image/bmp" style="display: none;" required>
                    </div>

                    <!-- Preview Section -->
                    <div class="preview-section" id="previewSection">
                        <div class="text-center">
                            <img id="imagePreview" alt="Preview">
                            <div class="mt-3">
                                <small class="text-muted" id="fileName"></small>
                            </div>
                        </div>
                    </div>

                    <!-- Response Messages -->
                    <div id="response"></div>

                    <!-- Buttons -->
                    <div class="text-center">
                        <button type="submit" class="btn btn-detect btn-primary" id="submitBtn" style="display: none;">
                            <i class="bi bi-play-circle"></i> Start Detection
                        </button>
                        <button type="button" class="btn btn-back" id="cancelBtn" style="display: none;">
                            <i class="bi bi-x-circle"></i> Clear
                        </button>
                    </div>
                </form>

                <!-- Instructions -->
                <div class="instructions">
                    <h4><i class="bi bi-info-circle"></i> How it works:</h4>
                    <ol>
                        <li>Select or drag & drop an image (JPG, PNG, GIF, BMP)</li>
                        <li>Click "Start Detection" to upload</li>
                        <li>Wait for the YOLO algorithm to process</li>
                        <li>View detected objects with confidence scores</li>
                        <li>Save results to your detection history</li>
                    </ol>
                </div>
            </div>

            <div class="card-footer bg-white text-center py-3">
                <a href="${pageContext.request.contextPath}/" class="btn btn-sm btn-outline-secondary">
                    <i class="bi bi-house"></i> Back to Home
                </a>
                <a href="${pageContext.request.contextPath}/home" class="btn btn-sm btn-outline-primary">
                    <i class="bi bi-list"></i> View Results
                </a>
            </div>
        </div>
    </div>

    <!-- Loading Spinner -->
    <div class="spinner-overlay" id="spinnerOverlay">
        <div class="spinner-border text-light" role="status">
            <span class="visually-hidden">Loading...</span>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        const uploadArea = document.getElementById('uploadArea');
        const imageFile = document.getElementById('imageFile');
        const imagePreview = document.getElementById('imagePreview');
        const previewSection = document.getElementById('previewSection');
        const fileName = document.getElementById('fileName');
        const submitBtn = document.getElementById('submitBtn');
        const cancelBtn = document.getElementById('cancelBtn');
        const detectionForm = document.getElementById('detectionForm');
        const responseDiv = document.getElementById('response');
        const spinnerOverlay = document.getElementById('spinnerOverlay');

        // Click to browse
        uploadArea.addEventListener('click', () => imageFile.click());

        // Drag and drop events
        uploadArea.addEventListener('dragover', (e) => {
            e.preventDefault();
            uploadArea.classList.add('dragover');
        });

        uploadArea.addEventListener('dragleave', () => {
            uploadArea.classList.remove('dragover');
        });

        uploadArea.addEventListener('drop', (e) => {
            e.preventDefault();
            uploadArea.classList.remove('dragover');
            const files = e.dataTransfer.files;
            if (files.length > 0) {
                imageFile.files = files;
                handleFileSelect();
            }
        });

        // File input change
        imageFile.addEventListener('change', handleFileSelect);

        function handleFileSelect() {
            if (imageFile.files.length > 0) {
                const file = imageFile.files[0];
                const reader = new FileReader();

                reader.onload = (e) => {
                    imagePreview.src = e.target.result;
                    fileName.textContent = file.name + ' (' + formatFileSize(file.size) + ')';
                    previewSection.classList.add('show');
                    submitBtn.style.display = 'inline-block';
                    cancelBtn.style.display = 'inline-block';
                };

                reader.readAsDataURL(file);
            }
        }

        // Cancel button
        cancelBtn.addEventListener('click', () => {
            imageFile.value = '';
            previewSection.classList.remove('show');
            submitBtn.style.display = 'none';
            cancelBtn.style.display = 'none';
            responseDiv.innerHTML = '';
        });

        // Form submission
        detectionForm.addEventListener('submit', (e) => {
            e.preventDefault();

            if (imageFile.files.length === 0) {
                showError('Please select an image file');
                return;
            }

            const formData = new FormData(detectionForm);
            spinnerOverlay.classList.add('show');

            fetch('${pageContext.request.contextPath}/upload', {
                method: 'POST',
                body: formData
            })
            .then(response => response.json())
            .then(data => {
                spinnerOverlay.classList.remove('show');
                if (data.status === 'success') {
                    showSuccess(data.message);
                    setTimeout(() => {
                        window.location.href = '${pageContext.request.contextPath}/home';
                    }, 2000);
                } else {
                    showError(data.message || 'Detection failed');
                }
            })
            .catch(error => {
                spinnerOverlay.classList.remove('show');
                showError('Error: ' + error.message);
            });
        });

        function showSuccess(message) {
            responseDiv.innerHTML = '<div class="alert alert-success alert-dismissible fade show" role="alert">' +
                '<i class="bi bi-check-circle"></i> ' + message +
                '<button type="button" class="btn-close" data-bs-dismiss="alert"></button>' +
                '</div>';
        }

        function showError(message) {
            responseDiv.innerHTML = '<div class="alert alert-danger alert-dismissible fade show" role="alert">' +
                '<i class="bi bi-exclamation-circle"></i> ' + message +
                '<button type="button" class="btn-close" data-bs-dismiss="alert"></button>' +
                '</div>';
        }

        function formatFileSize(bytes) {
            if (bytes === 0) return '0 Bytes';
            const k = 1024;
            const sizes = ['Bytes', 'KB', 'MB'];
            const i = Math.floor(Math.log(bytes) / Math.log(k));
            return Math.round(bytes / Math.pow(k, i) * 100) / 100 + ' ' + sizes[i];
        }
    </script>
</body>
</html>
