<%@ page import="tecsup.edu.pe.semana05.models.entities.Administrador" %>
<%@ page import="tecsup.edu.pe.semana05.services.CursoService" %>
<%@ page import="tecsup.edu.pe.semana05.services.impl.CursoServiceImpl" %>
<%@ page import="tecsup.edu.pe.semana05.models.entities.Curso" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Eliminar Curso</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .delete-box {
            max-width: 450px;
            margin: 10% auto;
        }
        .card {
            border-radius: 1rem;
        }
        .card-header {
            border-top-left-radius: 1rem;
            border-top-right-radius: 1rem;
        }
    </style>
</head>
<body>

<%
    HttpSession misesion = request.getSession();
    if (misesion.getAttribute("eladministrador") == null) {
        response.sendRedirect("error.jsp");
    } else {
        Administrador adm = (Administrador) misesion.getAttribute("eladministrador");
        String nombre = adm.getNombres() + " " + adm.getApellidos();

        String codigo = request.getParameter("id");

        // Obtener datos del curso
        CursoService servicio = new CursoServiceImpl();
        Curso curso = servicio.find(codigo);
%>

<div class="delete-box">
    <div class="card shadow-sm border-0">
        <div class="card-header bg-danger text-white text-center">
            <h5 class="m-0">Confirmar eliminación</h5>
        </div>
        <div class="card-body text-center">
            <p class="mb-4">¿Seguro que deseas eliminar el curso
                <strong><%= curso.getNombre() %></strong>
                con código <strong><%= curso.getCodigo() %></strong>?</p>

            <form action="cController" method="post" class="d-flex justify-content-center gap-2">
                <input type="hidden" name="accion" value="eliminar"/>
                <input type="hidden" name="txtCodigo" value="<%= curso.getCodigo() %>"/>

                <button type="submit" class="btn btn-danger px-4">Eliminar</button>
                <a href="cursoMan.jsp" class="btn btn-outline-secondary px-4">Cancelar</a>
            </form>
        </div>
    </div>
</div>

<% } %>
</body>
</html>
