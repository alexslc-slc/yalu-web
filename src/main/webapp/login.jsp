<%-- 
    Document   : login
    Created on : 5 abr. 2026, 7:01:53 p. m.
    Author     : Alexander
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Iniciar sesión — Yalú</title>
    </head>
    <body>

        <h1>Librería Bazar Yalú</h1>
        <h2>Inicia sesión para continuar</h2>

        <button id="btnGoogle">Entrar con Google</button>
        <p id="mensaje"></p>

        <!-- Firebase SDKs -->
        <script src="https://www.gstatic.com/firebasejs/10.12.0/firebase-app-compat.js"></script>
        <script src="https://www.gstatic.com/firebasejs/10.12.0/firebase-auth-compat.js"></script>
        <script src="${pageContext.request.contextPath}/js/firebaseConfig.js"></script>
        <script>

            firebase.initializeApp(firebaseConfig);
            const auth = firebase.auth();
            const provider = new firebase.auth.GoogleAuthProvider();

            document.getElementById('btnGoogle').addEventListener('click', function () {
                document.getElementById('mensaje').textContent = 'Conectando...';

                auth.signInWithPopup(provider)
                        .then(function (result) {
                            // Obtenemos el token de Firebase
                            return result.user.getIdToken();
                        })
                        .then(function (token) {
                            // Mandamos el token al Servlet
                            document.getElementById('mensaje').textContent = 'Verificando...';

                            fetch('login', {
                                method: 'POST',
                                headers: {'Content-Type': 'application/x-www-form-urlencoded'},
                                body: 'firebaseToken=' + encodeURIComponent(token)
                            })
                                    .then(r => r.json())
                                    .then(data => {
                                        if (data.ok) {
                                            window.location.href = 'productos';
                                        } else {
                                            document.getElementById('mensaje').textContent = 'Error: ' + data.error;
                                        }
                                    });
                        })
                        .catch(function (error) {
                            document.getElementById('mensaje').textContent = 'Error: ' + error.message;
                        });
            });
        </script>

    </body>
</html>