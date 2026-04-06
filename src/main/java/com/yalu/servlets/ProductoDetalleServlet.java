package com.yalu.servlets;

import com.google.gson.*;
import com.yalu.util.ApiClient;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet("/producto")
public class ProductoDetalleServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String id = req.getParameter("id");
        if (id == null) {
            resp.sendRedirect("productos");
            return;
        }

        String json = ApiClient.get("/catalogo/productos/" + id + "/?format=json");
        JsonObject obj = JsonParser.parseString(json).getAsJsonObject();

        // datos básicos
        req.setAttribute("id", obj.get("id").getAsInt());
        req.setAttribute("nombre", obj.get("nombre").getAsString());
        req.setAttribute("descripcion", obj.get("descripcion").getAsString());
        req.setAttribute("precio", obj.get("precio_base").getAsDouble());
        req.setAttribute("tieneStock", obj.get("tiene_stock").getAsBoolean());

        // categoria y marca (son objetos anidados)
        JsonObject cat = obj.getAsJsonObject("categoria");
        req.setAttribute("categoria", cat != null ? cat.get("nombre").getAsString() : "");

        // variantes
        List<Map<String, Object>> variantes = new ArrayList<>();
        JsonArray vars = obj.getAsJsonArray("variantes");
        if (vars != null) {
            for (JsonElement v : vars) {
                JsonObject vo = v.getAsJsonObject();
                Map<String, Object> var = new HashMap<>();
                var.put("id", vo.get("id").getAsInt());
                var.put("nombre", vo.get("nombre_variante").getAsString());
                var.put("precio", vo.get("precio").getAsString());
                var.put("stock", vo.get("stock").getAsInt());
                variantes.add(var);
            }
        }
        req.setAttribute("variantes", variantes);

        // imágenes
        List<String> imagenes = new ArrayList<>();
        JsonArray imgs = obj.getAsJsonArray("imagenes");
        if (imgs != null) {
            for (JsonElement img : imgs) {
                JsonElement urlEl = img.getAsJsonObject().get("imagen_url");
                if (urlEl != null && !urlEl.isJsonNull()) {
                    imagenes.add(urlEl.getAsString());
                }
            }
        }
        req.setAttribute("imagenes", imagenes);

        req.getRequestDispatcher("/WEB-INF/views/productoDetalle.jsp")
                .forward(req, resp);
    }
}
