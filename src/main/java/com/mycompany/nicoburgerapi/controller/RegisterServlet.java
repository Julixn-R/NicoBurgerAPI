package com.mycompany.nicoburgerapi.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servicio web para registro de usuarios
 */
@WebServlet("/api/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obtener datos enviados por el cliente
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        // Validación simple
        if (username != null && password != null) {
            out.println("{\"mensaje\":\"Usuario registrado correctamente\"}");
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("{\"error\":\"Datos incompletos\"}");
        }
    }
}
