package com.yalu.servlets;

import com.google.gson.Gson;
import com.yalu.modelos.Producto;
import com.yalu.util.ApiClient;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/producto")
public class ProductoDetalleServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String id = req.getParameter("id");

        if (id == null || id.isEmpty()) {
            resp.sendRedirect("productos");
            return;
        }

        try {
            // Llamamos a la API para un solo producto
            String json = ApiClient.get("/catalogo/productos/" + id + "/?format=json");

            // Como Django devuelve un objeto {} y no un array [], mapeamos directo
            Gson gson = new Gson();
            Producto producto = gson.fromJson(json, Producto.class);

            req.setAttribute("p", producto);
            req.getRequestDispatcher("/WEB-INF/views/detalle.jsp").forward(req, resp);

        } catch (IOException e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "No se pudo conectar con la API de Django");
        }
    }
}
