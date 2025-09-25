<%@ page import="tecsup.edu.pe.semana05.models.entities.Administrador" %>
<%@ page import="tecsup.edu.pe.semana05.services.CursoService" %>
<%@ page import="tecsup.edu.pe.semana05.services.impl.CursoServiceImpl" %>
<%@ page import="tecsup.edu.pe.semana05.models.entities.Curso" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Actualizar Curso</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body {
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            background-color: #f8f9fa;
        }
    </style>
</head>
<body>

<%
    HttpSession misesion = request.getSession();
    if(misesion.getAttribute("eladministrador")==null){
        response.sendRedirect("error.jsp");
    } else {
        Administrador adm = (Administrador)misesion.getAttribute("eladministrador");
        String nombre = adm.getNombres() + " " + adm.getApellidos();

        String codigo = request.getParameter("id");
        CursoService servicio = new CursoServiceImpl();
        Curso curso = servicio.find(codigo);
%>

<div class="container">
    <jsp:include page="master.jsp" />

    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow-lg border-0 rounded-3">
                <div class="card-header bg-white text-dark text-center">
                    <h4 class="mb-0">ACTUALIZAR CURSO</h4>
                </div>
                <div class="card-body">
                    <form action="cController" method="post">
                        <input type="hidden" name="accion" value="actualizar"/>

                        <div class="row mb-3 align-items-center">
                            <label for="txtCodigo" class="col-sm-4 col-form-label">Código</label>
                            <div class="col-sm-8">
                                <input type="text" class="form-control" id="txtCodigo" name="txtCodigo"
                                       value="<%=curso.getCodigo()%>" readonly>
                            </div>
                        </div>

                        <div class="row mb-3 align-items-center">
                            <label for="txtNombre" class="col-sm-4 col-form-label">Nombre</label>
                            <div class="col-sm-8">
                                <input type="text" class="form-control" id="txtNombre" name="txtNombre" maxlength="50"
                                       value="<%=curso.getNombre()%>" required>
                            </div>
                        </div>

                        <div class="row mb-3 align-items-center">
                            <label for="txtCreditos" class="col-sm-4 col-form-label">Créditos</label>
                            <div class="col-sm-8">
                                <input type="number" class="form-control" id="txtCreditos" name="txtCreditos" min="1" max="20"
                                       value="<%=curso.getCreditos()%>" required>
                            </div>
                        </div>

                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-success btn-lg">Actualizar</button>
                            <a href="cursoMan.jsp" class="btn btn-secondary btn-lg">Cancelar</a>
                        </div>
                    </form>
                </div>

            </div>
        </div>
    </div>
</div>

<% } %>
</body>
</html>
