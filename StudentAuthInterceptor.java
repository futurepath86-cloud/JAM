package com.futurepath.config;

import com.futurepath.model.Student;
import com.futurepath.repository.StudentRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class StudentAuthInterceptor implements HandlerInterceptor {

    private final StudentRepository studentRepository;

    public StudentAuthInterceptor(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {

        HttpSession session = request.getSession(false);

        if (session == null) {
            response.sendRedirect(
                    request.getContextPath() + "/student/login");
            return false;
        }

        boolean isAdmin = Boolean.TRUE.equals(
                session.getAttribute("adminAuthenticated"));

        String path = request.getServletPath();

        // Allow admin to view student-facing pages.
        // Do not grant access to personal account pages.
        if (isAdmin
                && "GET".equalsIgnoreCase(request.getMethod())
                && !path.equals("/student/profile")
                && !path.equals("/student/settings")
                && !path.equals("/student/login")
                && !path.equals("/student/register")) {
            return true;
        }

        // Normal student authentication.
        Boolean authenticated =
                (Boolean) session.getAttribute("studentAuthenticated");

        Long studentId =
                (Long) session.getAttribute("studentId");

        if (!Boolean.TRUE.equals(authenticated) || studentId == null) {
            clearStudentSession(session);

            response.sendRedirect(
                    request.getContextPath() + "/student/login");
            return false;
        }

        Student student = studentRepository.findById(studentId)
                .orElse(null);

        if (student == null
                || !"ACTIVE".equalsIgnoreCase(
                        student.getAccountStatus())) {

            clearStudentSession(session);

            response.sendRedirect(
                    request.getContextPath() + "/student/login");
            return false;
        }

        return true;
    }

    private void clearStudentSession(HttpSession session) {
        session.removeAttribute("studentAuthenticated");
        session.removeAttribute("studentId");
        session.removeAttribute("studentName");
    }
}