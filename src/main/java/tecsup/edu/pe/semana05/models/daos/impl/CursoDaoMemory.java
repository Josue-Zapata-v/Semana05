package tecsup.edu.pe.semana05.models.daos.impl;

import tecsup.edu.pe.semana05.models.daos.CursoDao;
import tecsup.edu.pe.semana05.models.entities.Curso;

import java.util.ArrayList;
import java.util.List;

public class CursoDaoMemory implements CursoDao {
    private static List<Curso> cursos = new ArrayList<>();

    static {
        cursos.add(new Curso("100", "Programer", 3));
        cursos.add(new Curso("200", "Developer", 4));
        cursos.add(new Curso("300", "Expert", 5));
    }

    @Override
    public void create(Curso curso) {
        cursos.add(curso);
    }

    @Override
    public Curso find(String id) {
        return cursos.stream()
                .filter(c -> c.getCodigo().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Curso> findAll() {
        return new ArrayList<>(cursos);
    }

    @Override
    public void update(Curso curso) {
        for (int i = 0; i < cursos.size(); i++) {
            if (cursos.get(i).getCodigo().equalsIgnoreCase(curso.getCodigo())) {
                cursos.set(i, curso); // reemplaza el curso
                break;
            }
        }
    }

    @Override
    public void delete(String id) {
        cursos.removeIf(c -> c.getCodigo().equalsIgnoreCase(id));
    }

    @Override
    public List<Curso> findByNombre(String nombre) {
        List<Curso> resultado = new ArrayList<>();
        for (Curso c : cursos) {
            if (c.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    @Override
    public List<Curso> finByRangeCreditos(int min, int max) {
        List<Curso> resultado = new ArrayList<>();
        for (Curso c : cursos) {
            if (c.getCreditos() >= min && c.getCreditos() <= max) {
                resultado.add(c);
            }
        }
        return resultado;
    }
}
