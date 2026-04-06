<%-- 
    Document   : checkout
    Created on : 5 abr. 2026, 7:30:28 p. m.
    Author     : Alexander
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Checkout — Yalú</title>
</head>
<body>

<a href="carrito">← Volver al carrito</a>
<h1>Finalizar compra</h1>

<c:if test="${empty sessionScope.uid}">
    <p>Debes <a href="login">iniciar sesión</a> para continuar.</p>
</c:if>

<c:if test="${not empty sessionScope.uid}">

    <h3>Hola, ${sessionScope.nombre} ${sessionScope.apellido}</h3>

    <h3>Resumen del pedido</h3>
    <table border="1" cellpadding="8">
        <tr>
            <th>Producto</th>
            <th>Cantidad</th>
            <th>Subtotal</th>
        </tr>
        <c:forEach items="${carrito}" var="item">
            <tr>
                <td>${item.nombre}</td>
                <td>${item.cantidad}</td>
                <td>S/. <fmt:formatNumber value="${item.subtotal}" pattern="#,##0.00"/></td>
            </tr>
        </c:forEach>
        <tr>
            <td colspan="2"><strong>Total</strong></td>
            <td><strong>S/. <fmt:formatNumber value="${total}" pattern="#,##0.00"/></strong></td>
        </tr>
    </table>

    <br/>
    <form method="post" action="checkout">

        <h3>Método de entrega</h3>
        <select name="metodoEntrega" required>
            <option value="recojo">Recojo en tienda</option>
            <option value="delivery">Delivery a domicilio</option>
            <option value="courier">Courier (Olva, Shalom)</option>
        </select>

        <br/><br/>
        <h3>Comprobante</h3>
        <select name="tipoComprobante" required>
            <option value="boleta">Boleta</option>
            <option value="factura">Factura</option>
        </select>

        <br/><br/>
        <h3>Observaciones (opcional)</h3>
        <textarea name="observacion" rows="3" cols="40" 
                  placeholder="Indicaciones para el delivery, etc."></textarea>

        <br/><br/>
        <button type="submit">Confirmar pedido</button>

    </form>

</c:if>

</body>
</html>