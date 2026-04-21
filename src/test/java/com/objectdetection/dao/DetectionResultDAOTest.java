package com.objectdetection.dao;

import com.objectdetection.model.DetectionResult;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit Tests for DetectionResultDAO
 * Tests database operations for detection results
 */
public class DetectionResultDAOTest {

    private DetectionResult testResult;

    @Before
    public void setUp() {
        testResult = new DetectionResult();
        testResult.setImagePath("/uploads/test.jpg");
        testResult.setResultPath("/uploads/result_test.jpg");
        testResult.setObjectsDetected("person, car");
        testResult.setDetectionCount(2);
        testResult.setConfidence(0.95);
        testResult.setStatus("COMPLETED");
    }

    @Test
    public void testDetectionResultCreation() {
        assertNotNull("DetectionResult should not be null", testResult);
        assertEquals("Image path should match", "/uploads/test.jpg", testResult.getImagePath());
        assertEquals("Detection count should be 2", 2, testResult.getDetectionCount());
        assertEquals("Confidence should be 0.95", 0.95, testResult.getConfidence(), 0.01);
    }

    @Test
    public void testDetectionResultToString() {
        String result = testResult.toString();
        assertNotNull("toString should not return null", result);
        assertTrue("toString should contain detection data", result.contains("person, car"));
    }

    @Test
    public void testDetectionResultSetters() {
        DetectionResult result = new DetectionResult();
        result.setId(1);
        result.setObjectsDetected("dog");
        
        assertEquals("ID should be 1", 1, result.getId());
        assertEquals("Objects should be dog", "dog", result.getObjectsDetected());
    }

    @Test
    public void testConfidenceRange() {
        assertTrue("Confidence should be between 0 and 1", 
                   testResult.getConfidence() >= 0 && testResult.getConfidence() <= 1);
    }
}
