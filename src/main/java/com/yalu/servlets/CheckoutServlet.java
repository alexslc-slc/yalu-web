/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.yalu.servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.*;
import com.yalu.modelos.ItemCarrito;
import com.yalu.util.ApiClient;
import java.io.IOException;
import java.util.List;
import javax.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    // GET → muestra el formulario de checkout
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Si no está logueado, manda al login
        if (req.getSession().getAttribute("uid") == null) {
            resp.sendRedirect("login");
            return;
        }

        // Si el carrito está vacío, manda al catálogo
        List<ItemCarrito> carrito = obtenerCarrito(req);
        if (carrito.isEmpty()) {
            resp.sendRedirect("productos");
            return;
        }

        double total = carrito.stream()
                .mapToDouble(ItemCarrito::getSubtotal).sum();

        req.setAttribute("carrito", carrito);
        req.setAttribute("total", total);
        req.getRequestDispatcher("/WEB-INF/views/checkout.jsp")
                .forward(req, resp);
    }

    // POST → crea el pedido en Django
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        String uid = (String) session.getAttribute("uid");
        String metodoEntrega = req.getParameter("metodoEntrega");
        String tipoComprobante = req.getParameter("tipoComprobante");
        String observacion = req.getParameter("observacion");
        if (observacion == null) {
            observacion = "";
        }

        List<ItemCarrito> carrito = obtenerCarrito(req);
        double total = carrito.stream()
                .mapToDouble(ItemCarrito::getSubtotal).sum();

        // Construir el JSON para Django
        JsonObject body = new JsonObject();
        body.addProperty("uid", uid);
        body.addProperty("metodo_entrega", metodoEntrega);
        body.addProperty("tipo_comprobante", tipoComprobante);
        body.addProperty("observacion", observacion);
        body.addProperty("costo_envio", 0);
        body.addProperty("descuento", 0);

        JsonArray items = new JsonArray();
        for (ItemCarrito item : carrito) {
            JsonObject it = new JsonObject();
            it.addProperty("producto_id", item.getProductoId());
            if (item.getVarianteId() > 0) {
                it.addProperty("variante_id", item.getVarianteId());
            }
            it.addProperty("cantidad", item.getCantidad());
            items.add(it);
        }
        body.add("items", items);

        try {
            String respJson = ApiClient.post(
                    "/ventas/pedidos/crear/", body.toString());

            JsonObject respuesta = JsonParser.parseString(respJson)
                    .getAsJsonObject();

            // Limpia el carrito
            session.removeAttribute("carrito");

            // Manda a la página de confirmación
            req.setAttribute("codigo", respuesta.get("codigo").getAsString());
            req.setAttribute("total", respuesta.get("total").getAsString());
            req.setAttribute("estado", respuesta.get("estado").getAsString());
            req.getRequestDispatcher("/WEB-INF/views/confirmacion.jsp")
                    .forward(req, resp);

        } catch (Exception e) {
            req.setAttribute("error", "Error al procesar el pedido: " + e.getMessage());
            req.setAttribute("carrito", carrito);
            req.setAttribute("total", total);
            req.getRequestDispatcher("/WEB-INF/views/checkout.jsp")
                    .forward(req, resp);
        }
    }

    @SuppressWarnings("unchecked")
    private List<ItemCarrito> obtenerCarrito(HttpServletRequest req) {
        List<ItemCarrito> carrito
                = (List<ItemCarrito>) req.getSession().getAttribute("carrito");
        if (carrito == null) {
            carrito = new java.util.ArrayList<>();
        }
        return carrito;
    }
}
