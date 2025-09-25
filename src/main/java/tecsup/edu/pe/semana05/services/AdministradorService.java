package tecsup.edu.pe.semana05.services;

import tecsup.edu.pe.semana05.models.entities.Administrador;

public interface AdministradorService {

    Administrador validar(String user, String password);

}
