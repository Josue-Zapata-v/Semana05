package tecsup.edu.pe.semana05.services.impl;

import tecsup.edu.pe.semana05.models.daos.CursoDao;
import tecsup.edu.pe.semana05.models.daos.impl.CursoDaoCallableStatement;
import tecsup.edu.pe.semana05.models.entities.Curso;
import tecsup.edu.pe.semana05.services.CursoService;

import java.util.List;

public class CursoServiceImpl implements CursoService {

    private final CursoDao cursoDao;

    public CursoServiceImpl() {
        this.cursoDao = new CursoDaoCallableStatement();
    }

    @Override
    public void create(Curso curso) {
        cursoDao.create(curso);
    }

    @Override
    public Curso find(String id) {
        return cursoDao.find(id);
    }

    @Override
    public List<Curso> findAll() {
        return cursoDao.findAll();
    }

    @Override
    public void update(Curso curso) {
        cursoDao.update(curso);
    }

    @Override
    public void delete(String id) {
        cursoDao.delete(id);
    }

    @Override
    public List<Curso> findByNombre(String nombre) {
        return cursoDao.findByNombre(nombre);
    }

    @Override
    public List<Curso> findByRangeCreditos(int min, int max) {
        return cursoDao.finByRangeCreditos(min, max);
    }
}
