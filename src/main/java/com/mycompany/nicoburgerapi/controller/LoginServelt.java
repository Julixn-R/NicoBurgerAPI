package com.mycompany.nicoburgerapi.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servicio web para autenticación de usuarios
 */
@WebServlet("/api/login")
public class LoginServelt extends HttpServlet {

    // Usuario de prueba (simula base de datos)
    private final String USER = "admin";
    private final String PASS = "1234";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        // Validación de autenticación
        if (USER.equals(username) && PASS.equals(password)) {
            out.println("{\"mensaje\":\"Autenticación satisfactoria\"}");
        } else {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            out.println("{\"error\":\"Error en la autenticación\"}");
        }
    }
}
