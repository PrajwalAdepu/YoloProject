package com.objectdetection.servlet;

import com.objectdetection.model.DetectionResult;
import com.objectdetection.dao.DetectionResultDAO;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Result Servlet
 * Displays detailed results of object detection
 */
public class ResultServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int id = Integer.parseInt(idParam);
                DetectionResult result = DetectionResultDAO.getResultById(id);
                
                if (result != null) {
                    request.setAttribute("result", result);
                    request.getRequestDispatcher("/jsp/result-detail.jsp").forward(request, response);
                } else {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND, "Result not found");
                }
            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid result ID");
            }
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Result ID is required");
        }
    }
}
