package tecsup.edu.pe.semana05.services.impl;

import tecsup.edu.pe.semana05.models.daos.AdministradorDao;
import tecsup.edu.pe.semana05.models.daos.impl.AdministradorDaoCallableStatement;
import tecsup.edu.pe.semana05.models.entities.Administrador;
import tecsup.edu.pe.semana05.services.AdministradorService;

public class AdministradorServiceImpl implements AdministradorService {

    private final AdministradorDao administradorDao;

    public AdministradorServiceImpl() {
        this.administradorDao = new AdministradorDaoCallableStatement();
    }

    @Override
    public Administrador validar(String user, String password) {
        return administradorDao.validar(user, password);
    }
}
