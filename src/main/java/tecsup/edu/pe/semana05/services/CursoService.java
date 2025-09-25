package tecsup.edu.pe.semana05.services;

import tecsup.edu.pe.semana05.models.entities.Curso;
import java.util.List;

public interface CursoService {

    public void create(Curso curso);

    public Curso find(String id);

    public List<Curso> findAll();

    public void update(Curso curso);

    public void delete(String id);

    public List<Curso> findByNombre(String nombre);

    public List<Curso> findByRangeCreditos(int min, int max);
}
