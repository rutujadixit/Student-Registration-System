package com.example.web;

import javax.servlet.http.HttpServlet;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.example.model.*;
import com.example.dao.StudentDao;

@WebServlet({"/register", "/list", "/edit", "/update", "/delete"})

public class StudentServlet extends HttpServlet {
	
	private StudentDao dao = new StudentDao();
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    String action = request.getServletPath();

	    try {
	        switch (action) {
	            case "/edit":
	                int id = Integer.parseInt(request.getParameter("id"));
	                Student existing = dao.getStudent(id);
	                request.setAttribute("student", existing);
	                request.getRequestDispatcher("edit.jsp").forward(request, response);
	                break;
	            case "/delete":
	                int delId = Integer.parseInt(request.getParameter("id"));
	                dao.deleteStudent(delId);
	                response.sendRedirect("list");
	                break;
	            default:
	                request.setAttribute("listStudents", dao.listAllStudents());
	                request.getRequestDispatcher("list.jsp").forward(request, response);
	        }
	    } catch (Exception e) {
	        throw new ServletException(e);
	    }
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    String action = request.getServletPath();

	    try {
	        if (action.equals("/update")) {
	            Student s = new Student();
	            s.setId(Integer.parseInt(request.getParameter("id")));
	            s.setName(request.getParameter("name"));
	            s.setEmail(request.getParameter("email"));
	            s.setCourse(request.getParameter("course"));
	            s.setPhone(request.getParameter("phone"));

	            dao.updateStudent(s);
	            response.sendRedirect("list");
	        } else {
	            // Register new
	            Student s = new Student();
	            s.setName(request.getParameter("name"));
	            s.setEmail(request.getParameter("email"));
	            s.setCourse(request.getParameter("course"));
	            s.setPhone(request.getParameter("phone"));

	            dao.insertStudent(s);
	            response.sendRedirect("list");
	        }
	    } catch (Exception e) {
	        throw new ServletException(e);
	    }
	}
}
