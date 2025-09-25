package tecsup.edu.pe.semana05.controllers;

import tecsup.edu.pe.semana05.models.entities.Curso;
import tecsup.edu.pe.semana05.services.CursoService;
import tecsup.edu.pe.semana05.services.impl.CursoServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import java.io.IOException;

@WebServlet(name = "CursoController", urlPatterns = {"/cController", "/cursos", "/cursoController"})
public class CursoController extends HttpServlet {

    private final CursoService servicio = new CursoServiceImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // leer acción (puede venir del formulario del navbar)
        String accion = request.getParameter("accion");

        if ("buscar".equalsIgnoreCase(accion)) {
            String criterio = request.getParameter("txtBuscar");
            List<Curso> resultados;
            if (criterio == null || criterio.trim().isEmpty()) {
                // si no hay criterio, devolvemos todos
                resultados = servicio.findAll();
            } else {
                resultados = servicio.findByNombre(criterio.trim());
            }
            // poner resultados en request y enviar a la vista
            request.setAttribute("listaCursos", resultados);
            request.getRequestDispatcher("cursoMan.jsp").forward(request, response);
            return;
        }

        // Acción por defecto: listar todos
        List<Curso> all = servicio.findAll();
        request.setAttribute("listaCursos", all);
        request.getRequestDispatcher("cursoMan.jsp").forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        switch (accion) {
            case "insertar": {
                Curso curso = new Curso();
                curso.setCodigo(request.getParameter("txtCodigo"));
                curso.setNombre(request.getParameter("txtNombre"));
                curso.setCreditos(Integer.parseInt(request.getParameter("txtCreditos")));
                servicio.create(curso);
                break;
            }
            case "actualizar": {
                Curso curso = new Curso();
                curso.setCodigo(request.getParameter("txtCodigo"));
                curso.setNombre(request.getParameter("txtNombre"));
                curso.setCreditos(Integer.parseInt(request.getParameter("txtCreditos")));
                servicio.update(curso);
                break;
            }
            case "eliminar": {
                String codigo = request.getParameter("txtCodigo");
                servicio.delete(codigo);
                break;
            }
            default:
                System.out.println("Acción no reconocida: " + accion);
                break;
        }

        response.sendRedirect("cController");
    }
}
