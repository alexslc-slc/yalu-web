<%-- 
    Document   : detalle
    Created on : 5 abr. 2026, 1:34:38 p. m.
    Author     : Alexander
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>${nombre} — Yalú</title>
    </head>
    <body>

        <a href="productos">← Volver al catálogo</a>

        <h1>${nombre}</h1>
        <p><strong>Categoría:</strong> ${categoria}</p>
        <p>${descripcion}</p>
        <p><strong>Precio base:</strong> S/. ${precio}</p>

        <%-- Imágenes --%>
        <div>
            <c:forEach items="${imagenes}" var="img">
                <img src="${img}" width="200" alt="${nombre}"/>
            </c:forEach>
        </div>

        <%-- Variantes --%>
        <c:if test="${not empty variantes}">
            <h3>Variantes disponibles</h3>
            <table border="1" cellpadding="8">
                <tr>
                    <th>Variante</th>
                    <th>Precio</th>
                    <th>Stock</th>
                    <th></th>
                </tr>
                <c:forEach items="${variantes}" var="v">
                    <tr>
                        <td>${v.nombre}</td>
                        <td>S/. ${v.precio}</td>
                        <td>
                            <c:choose>
                                <c:when test="${v.stock > 0}">${v.stock} unid.</c:when>
                                <c:otherwise><span style="color:red;">Sin stock</span></c:otherwise>
                            </c:choose>
                        </td>
                        <td>
                            <c:if test="${v.stock > 0}">
                                <form method="post" action="carrito">
                                    <input type="hidden" name="productoId"    value="${id}"/>
                                    <input type="hidden" name="varianteId"    value="${v.id}"/>
                                    <input type="hidden" name="nombre"        value="${nombre} — ${v.nombre}"/>
                                    <input type="hidden" name="precio"        value="${v.precio}"/>
                                    <input type="number"  name="cantidad" value="1" min="1" max="${v.stock}" style="width:50px"/>
                                    <button type="submit">Agregar al carrito</button>
                                </form>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:if>

        <%-- Sin variantes: botón directo --%>
        <c:if test="${empty variantes}">
            <c:choose>
                <c:when test="${tieneStock}">
                    <form method="post" action="carrito">
                        <input type="hidden" name="productoId" value="${id}"/>
                        <input type="hidden" name="nombre"     value="${nombre}"/>
                        <input type="hidden" name="precio"     value="${precio}"/>
                        <input type="number"  name="cantidad" value="1" min="1" style="width:50px"/>
                        <button type="submit">Agregar al carrito</button>
                    </form>
                </c:when>
                <c:otherwise>
                    <p style="color:red;">Producto sin stock</p>
                </c:otherwise>
            </c:choose>
        </c:if>

    </body>
</html>