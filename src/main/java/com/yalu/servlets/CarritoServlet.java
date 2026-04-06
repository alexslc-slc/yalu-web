package com.yalu.servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.yalu.modelos.ItemCarrito;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpSession;

@WebServlet("/carrito")
public class CarritoServlet extends HttpServlet {

    // GET → muestra el carrito
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<ItemCarrito> carrito = obtenerCarrito(req);
        double total = carrito.stream().mapToDouble(ItemCarrito::getSubtotal).sum();

        req.setAttribute("carrito", carrito);
        req.setAttribute("total", total);
        req.getRequestDispatcher("/WEB-INF/views/carrito.jsp").forward(req, resp);
    }

    // POST → agrega un item
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int productoId = Integer.parseInt(req.getParameter("productoId"));
        int varianteId = 0;
        String varParam = req.getParameter("varianteId");
        if (varParam != null && !varParam.isEmpty()) {
            varianteId = Integer.parseInt(varParam);
        }

        String nombre = req.getParameter("nombre");
        double precio = Double.parseDouble(req.getParameter("precio"));
        int cantidad = Integer.parseInt(req.getParameter("cantidad"));

        List<ItemCarrito> carrito = obtenerCarrito(req);

        // Si ya existe el mismo producto+variante, suma la cantidad
        boolean encontrado = false;
        for (ItemCarrito item : carrito) {
            if (item.getProductoId() == productoId
                    && item.getVarianteId() == varianteId) {
                item.setCantidad(item.getCantidad() + cantidad);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            carrito.add(new ItemCarrito(productoId, varianteId,
                    nombre, precio, cantidad));
        }

        req.getSession().setAttribute("carrito", carrito);
        resp.sendRedirect("carrito");
    }

    // DELETE via POST con ?accion=eliminar&index=N
    private void eliminarItem(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        int index = Integer.parseInt(req.getParameter("index"));
        List<ItemCarrito> carrito = obtenerCarrito(req);
        if (index >= 0 && index < carrito.size()) {
            carrito.remove(index);
        }
        req.getSession().setAttribute("carrito", carrito);
        resp.sendRedirect("carrito");
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String accion = req.getParameter("accion");
        if ("eliminar".equals(accion)) {
            eliminarItem(req, resp);
        } else {
            super.service(req, resp);
        }
    }

    @SuppressWarnings("unchecked")
    private List<ItemCarrito> obtenerCarrito(HttpServletRequest req) {
        HttpSession session = req.getSession();
        List<ItemCarrito> carrito
                = (List<ItemCarrito>) session.getAttribute("carrito");
        if (carrito == null) {
            carrito = new ArrayList<>();
            session.setAttribute("carrito", carrito);
        }
        return carrito;
    }
}
