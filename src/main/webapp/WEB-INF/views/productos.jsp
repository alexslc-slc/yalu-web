<%-- 
    Document   : productos
    Created on : 5 abr. 2026, 1:11:31 p. m.
    Author     : Alexander
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Yalú — Productos</title>
    </head>
    <body>
        <div style="text-align:right; padding:8px;">
            <c:choose>
                <c:when test="${not empty sessionScope.uid}">
                    Hola, <strong>${sessionScope.nombre}</strong> &nbsp;|&nbsp;
                    <a href="carrito">Carrito</a> &nbsp;|&nbsp;
                    <a href="logout">Cerrar sesión</a>
                </c:when>
                <c:otherwise>
                    <a href="login">Iniciar sesión</a>
                </c:otherwise>
            </c:choose>
        </div>
        <h1>Librería Bazar Yalú</h1>
        <p>${total} productos encontrados</p>

        <form method="get" action="productos">
            <input type="text" name="search" placeholder="Buscar producto..." value="${param.search}"/>
            <button type="submit">Buscar</button>
        </form>

        <div>
            <c:forEach items="${productos}" var="p">
                <div style="border:1px solid #ccc; margin:10px; padding:10px; width:200px; display:inline-block;">

                    <c:if test="${not empty p.imagenPrincipal}">
                        <img src="${p.imagenPrincipal}" width="180" alt="${p.nombre}"/>
                    </c:if>

                    <h3>${p.nombre}</h3>
                    <p>${p.categoria}</p>
                    <p>S/. <fmt:formatNumber value="${p.precioBase}" pattern="#,##0.00"/></p>

                    <c:choose>
                        <c:when test="${p.tieneStock}">
                            <a href="producto?id=${p.id}">Ver detalle</a>
                        </c:when>
                        <c:otherwise>
                            <span style="color:red;">Sin stock</span>
                        </c:otherwise>
                    </c:choose>

                </div>
            </c:forEach>
        </div>

    </body>
</html>