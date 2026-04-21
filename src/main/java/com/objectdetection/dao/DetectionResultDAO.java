package com.objectdetection.dao;

import com.objectdetection.model.DetectionResult;
import com.objectdetection.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for DetectionResult
 * Handles database operations for detection results
 */
public class DetectionResultDAO {

    /**
     * Insert a new detection result
     */
    public static boolean insertDetectionResult(DetectionResult result) {
        String query = "INSERT INTO detection_results (image_path, result_path, objects_detected, detection_count, confidence, status, created_date) VALUES (?, ?, ?, ?, ?, ?, NOW())";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, result.getImagePath());
            stmt.setString(2, result.getResultPath());
            stmt.setString(3, result.getObjectsDetected());
            stmt.setInt(4, result.getDetectionCount());
            stmt.setDouble(5, result.getConfidence());
            stmt.setString(6, result.getStatus());
            
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            System.err.println("Error inserting detection result: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get all detection results
     */
    public static List<DetectionResult> getAllResults() {
        List<DetectionResult> results = new ArrayList<>();
        String query = "SELECT * FROM detection_results ORDER BY created_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                DetectionResult result = new DetectionResult();
                result.setId(rs.getInt("id"));
                result.setImagePath(rs.getString("image_path"));
                result.setResultPath(rs.getString("result_path"));
                result.setObjectsDetected(rs.getString("objects_detected"));
                result.setDetectionCount(rs.getInt("detection_count"));
                result.setConfidence(rs.getDouble("confidence"));
                result.setStatus(rs.getString("status"));
                result.setCreatedDate(rs.getTimestamp("created_date"));
                
                results.add(result);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving results: " + e.getMessage());
        }
        
        return results;
    }

    /**
     * Get detection result by ID
     */
    public static DetectionResult getResultById(int id) {
        String query = "SELECT * FROM detection_results WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                DetectionResult result = new DetectionResult();
                result.setId(rs.getInt("id"));
                result.setImagePath(rs.getString("image_path"));
                result.setResultPath(rs.getString("result_path"));
                result.setObjectsDetected(rs.getString("objects_detected"));
                result.setDetectionCount(rs.getInt("detection_count"));
                result.setConfidence(rs.getDouble("confidence"));
                result.setStatus(rs.getString("status"));
                result.setCreatedDate(rs.getTimestamp("created_date"));
                
                return result;
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving result by ID: " + e.getMessage());
        }
        
        return null;
    }

    /**
     * Delete detection result by ID
     */
    public static boolean deleteResultById(int id) {
        String query = "DELETE FROM detection_results WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, id);
            int rowsDeleted = stmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting result: " + e.getMessage());
            return false;
        }
    }

    /**
     * Update detection result status
     */
    public static boolean updateResultStatus(int id, String status) {
        String query = "UPDATE detection_results SET status = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, status);
            stmt.setInt(2, id);
            
            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.err.println("Error updating result status: " + e.getMessage());
            return false;
        }
    }
}
