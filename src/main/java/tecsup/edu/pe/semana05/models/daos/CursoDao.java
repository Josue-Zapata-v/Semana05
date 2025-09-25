package tecsup.edu.pe.semana05.models.daos;

import tecsup.edu.pe.semana05.models.entities.Curso;

import java.util.List;

public interface CursoDao extends EntidadDao<Curso, String> {
    public List<Curso> finByRangeCreditos(int min, int max);
    public List<Curso> findByNombre (String nombre);

}
