<%@ page import="tecsup.edu.pe.semana05.models.entities.Administrador" %>
<%@ page import="tecsup.edu.pe.semana05.models.entities.Curso" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<%
    HttpSession misesion = request.getSession();
    if(misesion.getAttribute("eladministrador")==null){
        response.sendRedirect("error.jsp");
    } else {
        Administrador adm = (Administrador)misesion.getAttribute("eladministrador");
        String nombre = adm.getNombres() + " " + adm.getApellidos();

        // Usar la lista enviada desde el controller (puede ser filtrada)
        List<Curso> listaCursos = (List<Curso>) request.getAttribute("listaCursos");
        if (listaCursos == null) {
            listaCursos = new ArrayList<>(); // Evitar null pointer
        }
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Mantenimiento de Cursos - <%=nombre %></title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <script src="https://kit.fontawesome.com/your-fa-kit.js" crossorigin="anonymous"></script>
</head>
<body>

<div class="container" style="margin-top:70px;">
    <div class="row mt-5">

        <jsp:include page="master.jsp" />

        <h1 class="mb-4">Mantenimiento de Cursos!</h1>

        <div style="padding: 10px;">
            <a class="btn btn-success" href="cursoInsertar.jsp">
                <i class="fa-solid fa-plus"></i> Nuevo Curso
            </a>
        </div>

        <table class="table table-dark table-hover">
            <thead>
            <tr align="center">
                <th>CÓDIGO</th>
                <th>NOMBRE</th>
                <th>CRÉDITOS</th>
                <th>ACCIONES</th>
            </tr>
            </thead>
            <tbody>
            <% for (Curso curso : listaCursos) { %>
            <tr align="center">
                <td><%=curso.getCodigo() %></td>
                <td><%=curso.getNombre() %></td>
                <td><%=curso.getCreditos() %></td>
                <td>
                    <a class="btn btn-danger btn-sm"
                       href="cursoEliminar.jsp?id=<%=curso.getCodigo() %>">
                        <i class="fa-solid fa-trash"></i> Borrar
                    </a>
                    <a class="btn btn-warning btn-sm"
                       href="cursoActualizar.jsp?id=<%=curso.getCodigo() %>">
                        <i class="fa-solid fa-pencil"></i> Actualizar
                    </a>
                </td>
            </tr>
            <% } %>
            </tbody>
        </table>

    </div>
</div>

</body>
<% } %>
</html>
