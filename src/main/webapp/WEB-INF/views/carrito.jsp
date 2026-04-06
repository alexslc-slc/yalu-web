<%-- 
    Document   : carrito
    Created on : 5 abr. 2026, 6:32:14 p. m.
    Author     : Alexander
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Carrito — Yalú</title>
    </head>
    <body>

        <a href="productos">← Seguir comprando</a>
        <h1>Tu carrito</h1>

        <c:choose>
            <c:when test="${empty carrito}">
                <p>Tu carrito está vacío.</p>
            </c:when>
            <c:otherwise>
                <table border="1" cellpadding="10">
                    <tr>
                        <th>Producto</th>
                        <th>Precio unit.</th>
                        <th>Cantidad</th>
                        <th>Subtotal</th>
                        <th></th>
                    </tr>
                    <c:forEach items="${carrito}" var="item" varStatus="loop">
                        <tr>
                            <td>${item.nombre}</td>
                            <td>S/. <fmt:formatNumber value="${item.precio}" pattern="#,##0.00"/></td>
                            <td>${item.cantidad}</td>
                            <td>S/. <fmt:formatNumber value="${item.subtotal}" pattern="#,##0.00"/></td>
                            <td>
                                <form method="post" action="carrito">
                                    <input type="hidden" name="accion" value="eliminar"/>
                                    <input type="hidden" name="index"  value="${loop.index}"/>
                                    <button type="submit">Quitar</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                    <tr>
                        <td colspan="3"><strong>Total</strong></td>
                        <td colspan="2">
                            <strong>S/. <fmt:formatNumber value="${total}" pattern="#,##0.00"/></strong>
                        </td>
                    </tr>
                </table>

                <br/>
                <a href="checkout">
                    <button>Proceder al pago</button>
                </a>
            </c:otherwise>
        </c:choose>

    </body>
</html>
