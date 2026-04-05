package com.yalu.servlets;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import com.yalu.modelos.Producto;
import com.yalu.util.ApiClient;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;

@WebServlet("/productos")
public class ProductosServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String search = req.getParameter("search");
        String categoria = req.getParameter("categoria");

        StringBuilder endpoint = new StringBuilder("/catalogo/productos/?format=json");
        if (search != null && !search.isEmpty()) {
            endpoint.append("&search=").append(search);
        }
        if (categoria != null && !categoria.isEmpty()) {
            endpoint.append("&categoria=").append(categoria);
        }

        String json = ApiClient.get(endpoint.toString());

        // --- EL CAMBIO ESTÁ AQUÍ ---
        // 1. Parseamos el JSON como un Array directamente, no como Objeto
        JsonArray resultados = JsonParser.parseString(json).getAsJsonArray();

        // 2. Mapeamos la lista de productos
        Type listType = new TypeToken<List<Producto>>() {
        }.getType();
        List<Producto> productos = new Gson().fromJson(resultados, listType);

        // 3. Enviamos a la vista
        req.setAttribute("productos", productos);
        req.setAttribute("total", productos.size()); // Usamos el tamaño de la lista como total
        req.getRequestDispatcher("/WEB-INF/views/productos.jsp").forward(req, resp);
    }
}
