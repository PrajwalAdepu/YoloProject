package com.objectdetection.servlet;

import com.objectdetection.model.DetectionResult;
import com.objectdetection.dao.DetectionResultDAO;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.impl.client.HttpClientBuilder;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.io.File;
import java.util.List;
import java.util.UUID;

/**
 * Upload Servlet
 * Handles image upload and calls Flask API for object detection
 */
public class UploadServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String UPLOAD_DIR = "uploads";
    private static final String FLASK_API_URL = "http://localhost:5000/detect"; // Configure as needed
    private static final long MAX_FILE_SIZE = 50 * 1024 * 1024; // 50MB
    
    private static final Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect to detection upload page
        request.getRequestDispatcher("/jsp/detection.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            // Verify multipart content
            if (!ServletFileUpload.isMultipartContent(request)) {
                sendJsonError(out, response, HttpServletResponse.SC_BAD_REQUEST,
                        "Form must have enctype=multipart/form-data.");
                return;
            }

            // Create upload directory
            String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIR;
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            // Parse upload request
            ServletFileUpload upload = new ServletFileUpload(new DiskFileItemFactory());
            upload.setMaxFileSize(MAX_FILE_SIZE);
            List<FileItem> items = upload.parseRequest(request);

            String imagePath = null;
            File uploadedFile = null;
            String originalFileName = null;

            // Extract and save uploaded file
            for (FileItem item : items) {
                if (!item.isFormField()) {
                    String fileName = new File(item.getName()).getName();
                    originalFileName = fileName;

                    // Validate file type
                    if (!isValidImageFile(fileName)) {
                        sendJsonError(out, response, HttpServletResponse.SC_BAD_REQUEST,
                                "Invalid file type. Only JPG, PNG, GIF, and BMP are allowed.");
                        return;
                    }

                    // Generate unique filename
                    String uniqueFileName = UUID.randomUUID().toString() + "_" + fileName;
                    String filePath = uploadPath + File.separator + uniqueFileName;
                    uploadedFile = new File(filePath);
                    item.write(uploadedFile);
                    imagePath = UPLOAD_DIR + "/" + uniqueFileName;
                }
            }

            if (uploadedFile == null || imagePath == null) {
                sendJsonError(out, response, HttpServletResponse.SC_BAD_REQUEST,
                        "No file uploaded.");
                return;
            }

            // Call Flask API for detection
            DetectionResponse flaskResponse = callFlaskApi(uploadedFile);

            if (flaskResponse == null || flaskResponse.getStatus().equals("error")) {
                sendJsonError(out, response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Flask API call failed: " + (flaskResponse != null ? flaskResponse.getMessage() : "Unknown error"));
                return;
            }

            // Create and save detection result
            DetectionResult result = new DetectionResult();
            result.setImagePath(imagePath);
            result.setResultPath(flaskResponse.getResultPath());
            result.setObjectsDetected(flaskResponse.getObjectsDetected());
            result.setDetectionCount(flaskResponse.getDetectionCount());
            result.setConfidence(flaskResponse.getConfidence());
            result.setStatus("COMPLETED");

            // Save to database
            boolean saved = DetectionResultDAO.insertDetectionResult(result);

            if (saved) {
                JsonObject successResponse = new JsonObject();
                successResponse.addProperty("status", "success");
                successResponse.addProperty("message", "Image uploaded and detection completed successfully");
                successResponse.addProperty("imagePath", imagePath);
                successResponse.addProperty("resultPath", flaskResponse.getResultPath());
                successResponse.addProperty("objectsDetected", flaskResponse.getObjectsDetected());
                successResponse.addProperty("detectionCount", flaskResponse.getDetectionCount());
                successResponse.addProperty("confidence", String.format("%.2f%%", flaskResponse.getConfidence() * 100));
                out.write(successResponse.toString());
            } else {
                sendJsonError(out, response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Failed to save detection result to database.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            sendJsonError(out, response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error: " + e.getMessage());
        } finally {
            out.close();
        }
    }

    /**
     * Calls Flask API to perform object detection
     *
     * @param imageFile The uploaded image file
     * @return DetectionResponse with Flask API response, or null if failed
     */
    private DetectionResponse callFlaskApi(File imageFile) {
        HttpClient httpClient = HttpClientBuilder.create().build();
        HttpPost httpPost = new HttpPost(FLASK_API_URL);

        try {
            // Build multipart request with the image file
            MultipartEntityBuilder builder = MultipartEntityBuilder.create();
            builder.addBinaryBody("file", imageFile);

            HttpEntity entity = builder.build();
            httpPost.setEntity(entity);

            // Execute request
            HttpResponse httpResponse = httpClient.execute(httpPost);
            int statusCode = httpResponse.getStatusLine().getStatusCode();

            if (statusCode == 200) {
                // Parse Flask API response
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(httpResponse.getEntity().getContent()));
                StringBuilder responseBody = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    responseBody.append(line);
                }
                reader.close();

                // Deserialize JSON response
                DetectionResponse response = gson.fromJson(responseBody.toString(), DetectionResponse.class);
                return response;
            } else {
                System.err.println("Flask API returned status code: " + statusCode);
                return null;
            }

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } finally {
            httpPost.releaseConnection();
        }
    }

    /**
     * Validates if the uploaded file is a valid image format
     *
     * @param fileName The name of the uploaded file
     * @return true if valid image file, false otherwise
     */
    private boolean isValidImageFile(String fileName) {
        String[] validExtensions = {"jpg", "jpeg", "png", "gif", "bmp"};
        String fileExtension = getFileExtension(fileName).toLowerCase();

        for (String ext : validExtensions) {
            if (ext.equals(fileExtension)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Extracts file extension from filename
     *
     * @param fileName The filename
     * @return The file extension without the dot
     */
    private String getFileExtension(String fileName) {
        int lastDot = fileName.lastIndexOf(".");
        if (lastDot == -1) {
            return "";
        }
        return fileName.substring(lastDot + 1);
    }

    /**
     * Sends a JSON error response
     *
     * @param out The PrintWriter to write to
     * @param response The HttpServletResponse
     * @param statusCode The HTTP status code
     * @param errorMessage The error message
     */
    private void sendJsonError(PrintWriter out, HttpServletResponse response, int statusCode, String errorMessage) {
        response.setStatus(statusCode);
        JsonObject errorResponse = new JsonObject();
        errorResponse.addProperty("status", "error");
        errorResponse.addProperty("message", errorMessage);
        out.write(errorResponse.toString());
    }

    /**
     * Inner class to represent Flask API response
     */
    public static class DetectionResponse {
        private String status;
        private String message;
        private String imagePath;
        private String resultPath;
        private String objectsDetected;
        private int detectionCount;
        private double confidence;

        // Getters and Setters
        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public String getImagePath() {
            return imagePath;
        }

        public void setImagePath(String imagePath) {
            this.imagePath = imagePath;
        }

        public String getResultPath() {
            return resultPath;
        }

        public void setResultPath(String resultPath) {
            this.resultPath = resultPath;
        }

        public String getObjectsDetected() {
            return objectsDetected;
        }

        public void setObjectsDetected(String objectsDetected) {
            this.objectsDetected = objectsDetected;
        }

        public int getDetectionCount() {
            return detectionCount;
        }

        public void setDetectionCount(int detectionCount) {
            this.detectionCount = detectionCount;
        }

        public double getConfidence() {
            return confidence;
        }

        public void setConfidence(double confidence) {
            this.confidence = confidence;
        }
    }
}
