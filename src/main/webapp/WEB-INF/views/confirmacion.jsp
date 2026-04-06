<%-- 
    Document   : confirmacion
    Created on : 5 abr. 2026, 7:31:59 p. m.
    Author     : Alexander
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Pedido confirmado — Yalú</title>
</head>
<body>

<h1>Pedido confirmado</h1>

<p>Tu pedido fue registrado exitosamente.</p>

<table border="1" cellpadding="10">
    <tr>
        <td><strong>Código de pedido</strong></td>
        <td>${codigo}</td>
    </tr>
    <tr>
        <td><strong>Total</strong></td>
        <td>S/. ${total}</td>
    </tr>
    <tr>
        <td><strong>Estado</strong></td>
        <td>${estado}</td>
    </tr>
</table>

<br/>
<a href="productos">Seguir comprando</a>
&nbsp;|&nbsp;
<a href="pedidos">Ver mis pedidos</a>

</body>
</html>