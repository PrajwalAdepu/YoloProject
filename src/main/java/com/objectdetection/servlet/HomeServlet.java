package com.objectdetection.servlet;

import com.objectdetection.model.DetectionResult;
import com.objectdetection.dao.DetectionResultDAO;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Home Servlet
 * Displays the home page and list of all detection results
 */
public class HomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Fetch all detection results from database
        List<DetectionResult> results = DetectionResultDAO.getAllResults();
        
        // Set attributes for JSP
        request.setAttribute("results", results);
        request.setAttribute("resultCount", results.size());
        
        // Forward to home page
        request.getRequestDispatcher("/jsp/home.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            DetectionResultDAO.deleteResultById(id);
        }
        
        // Redirect back to home
        response.sendRedirect(request.getContextPath() + "/home");
    }
}
