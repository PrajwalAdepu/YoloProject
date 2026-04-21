package com.objectdetection.servlet;

import com.objectdetection.model.DetectionResult;
import com.objectdetection.dao.DetectionResultDAO;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

/**
 * Detection Servlet
 * Handles image upload and triggers object detection
 */
public class DetectionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String UPLOAD_DIR = "uploads";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Redirect to detection page
        request.getRequestDispatcher("/jsp/detection.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        
        try {
            // Check if the request is multipart
            if (!ServletFileUpload.isMultipartContent(request)) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Form must have enctype=multipart/form-data.");
                return;
            }

            // Create upload directory if it doesn't exist
            String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIR;
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            // Parse the request
            ServletFileUpload upload = new ServletFileUpload(new DiskFileItemFactory());
            upload.setMaxFileSize(50 * 1024 * 1024); // 50MB max
            List<FileItem> items = upload.parseRequest(request);

            String imageName = null;
            File uploadedFile = null;

            for (FileItem item : items) {
                if (!item.isFormField()) {
                    String fileName = new File(item.getName()).getName();
                    String uniqueFileName = UUID.randomUUID().toString() + "_" + fileName;
                    String filePath = uploadPath + File.separator + uniqueFileName;
                    uploadedFile = new File(filePath);
                    item.write(uploadedFile);
                    imageName = uniqueFileName;
                }
            }

            if (imageName != null) {
                // Create detection result
                DetectionResult result = new DetectionResult();
                result.setImagePath(UPLOAD_DIR + "/" + imageName);
                result.setResultPath(UPLOAD_DIR + "/result_" + imageName);
                result.setObjectsDetected("person, car, dog"); // Mock data - replace with actual YOLO detection
                result.setDetectionCount(3); // Mock data
                result.setConfidence(0.95); // Mock data
                result.setStatus("COMPLETED");

                // Save to database
                if (DetectionResultDAO.insertDetectionResult(result)) {
                    response.getWriter().write("{\"status\": \"success\", \"message\": \"Image uploaded and detection completed\", \"imagePath\": \"" + result.getImagePath() + "\"}");
                } else {
                    response.getWriter().write("{\"status\": \"error\", \"message\": \"Failed to save detection result\"}");
                }
            } else {
                response.getWriter().write("{\"status\": \"error\", \"message\": \"No file uploaded\"}");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("{\"status\": \"error\", \"message\": \"" + e.getMessage() + "\"}");
        }
    }
}
