package com.yalu.servlets;

import com.google.gson.*;
import com.yalu.util.ApiClient;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    // GET → muestra la página de login
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Si ya está logueado, va directo a productos
        if (req.getSession().getAttribute("uid") != null) {
            resp.sendRedirect("productos");
            return;
        }
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }

    // POST → recibe el token de Firebase, verifica con Django
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String token = req.getParameter("firebaseToken");
        if (token == null || token.isEmpty()) {
            out.print("{\"ok\":false,\"error\":\"Token vacío\"}");
            return;
        }

        try {
            // Manda el token a Django
            String body = "{\"firebase_token\":\"" + token + "\"}";
            String jsonResp = ApiClient.post("/usuarios/login/", body);

            JsonObject respuesta = JsonParser.parseString(jsonResp).getAsJsonObject();
            JsonObject usuario = respuesta.getAsJsonObject("usuario");

            // Guarda los datos en sesión
            HttpSession session = req.getSession();
            session.setAttribute("uid",      usuario.get("firebase_uid").getAsString());
            session.setAttribute("nombre",   usuario.get("nombres").getAsString());
            session.setAttribute("apellido", usuario.get("apellidos").getAsString());
            session.setAttribute("email",    usuario.get("email").getAsString());

            out.print("{\"ok\":true}");

        } catch (Exception e) {
            out.print("{\"ok\":false,\"error\":\"Error al verificar con el servidor\"}");
        }
    }
}