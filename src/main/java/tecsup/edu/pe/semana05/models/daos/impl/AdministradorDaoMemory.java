package tecsup.edu.pe.semana05.models.daos.impl;

import tecsup.edu.pe.semana05.models.daos.AdministradorDao;
import tecsup.edu.pe.semana05.models.entities.Administrador;

public class AdministradorDaoMemory implements AdministradorDao {

    @Override
    public Administrador validar(String user, String p) {
        Administrador administrador = null;
        if (user.equals("admin") && p.equals("admin")) {
            administrador = new Administrador();
            administrador.setNombres("Juan");
            administrador.setApellidos("Perez");
        }
        return administrador;
    }
}
