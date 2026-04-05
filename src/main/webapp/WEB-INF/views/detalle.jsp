<%-- 
    Document   : detalle
    Created on : 5 abr. 2026, 1:34:38 p. m.
    Author     : Alexander
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Yalú — ${p.nombre}</title>
    </head>
    <body>

        <p><a href="productos">⬅ Volver al catálogo</a></p>

        <div style="display:flex; gap:20px;">
            <div>
                <c:if test="${not empty p.imagen}">
                    <img src="${p.imagen}" width="350" alt="${p.nombre}" style="border: 1px solid #ddd;"/>
                </c:if>
            </div>

            <div>
                <h1>${p.nombre}</h1>
                <p><strong>Categoría:</strong> ${p.categoria}</p>
                <p><strong>Marca:</strong> ${p.marca}</p>
                <hr>
                <h2 style="color: green;">
                    S/. <fmt:formatNumber value="${p.precioBase}" pattern="#,##0.00"/>
                </h2>

                <p><strong>Descripción:</strong><br>
                    ${p.descripcion}</p>

                <c:choose>
                    <c:when test="${p.tieneStock}">
                        <button type="button" style="padding:10px 20px; cursor:pointer;">
                            Añadir al Carrito
                        </button>
                    </c:when>
                    <c:otherwise>
                        <p style="color:red; font-weight:bold;">Agotado temporalmente</p>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

    </body>
</html>