package com.objectdetection.model;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * DetectionResult Model class
 * Represents the result of an object detection operation
 */
public class DetectionResult implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String imagePath;
    private String resultPath;
    private String objectsDetected;
    private int detectionCount;
    private double confidence;
    private Timestamp createdDate;
    private String status;

    public DetectionResult() {}

    public DetectionResult(String imagePath, String resultPath, String objectsDetected, 
                          int detectionCount, double confidence) {
        this.imagePath = imagePath;
        this.resultPath = resultPath;
        this.objectsDetected = objectsDetected;
        this.detectionCount = detectionCount;
        this.confidence = confidence;
        this.status = "COMPLETED";
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public String getResultPath() { return resultPath; }
    public void setResultPath(String resultPath) { this.resultPath = resultPath; }

    public String getObjectsDetected() { return objectsDetected; }
    public void setObjectsDetected(String objectsDetected) { this.objectsDetected = objectsDetected; }

    public int getDetectionCount() { return detectionCount; }
    public void setDetectionCount(int detectionCount) { this.detectionCount = detectionCount; }

    public double getConfidence() { return confidence; }
    public void setConfidence(double confidence) { this.confidence = confidence; }

    public Timestamp getCreatedDate() { return createdDate; }
    public void setCreatedDate(Timestamp createdDate) { this.createdDate = createdDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "DetectionResult{" +
                "id=" + id +
                ", imagePath='" + imagePath + '\'' +
                ", resultPath='" + resultPath + '\'' +
                ", objectsDetected='" + objectsDetected + '\'' +
                ", detectionCount=" + detectionCount +
                ", confidence=" + confidence +
                ", status='" + status + '\'' +
                '}';
    }
}
