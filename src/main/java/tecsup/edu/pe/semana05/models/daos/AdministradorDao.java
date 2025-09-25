package tecsup.edu.pe.semana05.models.daos;

import tecsup.edu.pe.semana05.models.entities.Administrador;

public interface AdministradorDao {

    Administrador validar(String user, String password);
}
