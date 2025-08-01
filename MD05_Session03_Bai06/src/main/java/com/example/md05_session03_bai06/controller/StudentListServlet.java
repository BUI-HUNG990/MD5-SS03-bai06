package com.example.md05_session03_bai06.controller;

import com.example.md05_session03_bai06.model.StudentDAO;
import com.example.md05_session03_bai06.model.UserLogin;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet(name = "StudentListServlet", value = "/students")
public class StudentListServlet extends HttpServlet {
    private StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        UserLogin user = (UserLogin) request.getSession().getAttribute("user");
        if (user == null || !user.isLogin()) {
            response.sendRedirect("login");
            return;
        }

        request.setAttribute("students", studentDAO.getAll());
        request.getRequestDispatcher("/views/list-students.jsp").forward(request, response);
    }
}