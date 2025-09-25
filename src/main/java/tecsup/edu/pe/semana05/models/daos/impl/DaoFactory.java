package tecsup.edu.pe.semana05.models.daos.impl;

import tecsup.edu.pe.semana05.models.daos.AdministradorDao;
import tecsup.edu.pe.semana05.models.daos.CursoDao;

public class DaoFactory {

    public static final int MEMORY = 1;
    public static final int DB = 2;

    private static final int tipo = DB;

    public static AdministradorDao getAdministradorDao() {
        switch (tipo) {
            case MEMORY:
                return new AdministradorDaoMemory();
            case DB:
                return new AdministradorDaoCallableStatement();
            default:
                throw new IllegalArgumentException("Tipo de DAO no soportado");
        }
    }

    // Devuelve un CursoDao
    public static CursoDao getCursoDao() {
        switch (tipo) {
            case MEMORY:
                return new CursoDaoMemory();
            case DB:
                return new CursoDaoCallableStatement();
            default:
                throw new IllegalArgumentException("Tipo de DAO no soportado");
        }
    }

}
