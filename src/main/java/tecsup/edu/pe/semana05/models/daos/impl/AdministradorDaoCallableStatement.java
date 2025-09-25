package tecsup.edu.pe.semana05.models.daos.impl;

import tecsup.edu.pe.semana05.models.daos.AdministradorDao;
import tecsup.edu.pe.semana05.models.entities.Administrador;
import tecsup.edu.pe.semana05.util.DBConn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdministradorDaoCallableStatement implements AdministradorDao {

    private Connection con;
    private ResultSet rs;
    private CallableStatement cst;

    @Override
    public Administrador validar(String user, String password) {
        Administrador administrador = null;

        try (Connection con = DBConn.getConnection()) {
            cst = con.prepareCall("{call sp_login(?,?)}");

            cst.setString(1, user);
            cst.setString(2, password);

            rs = cst.executeQuery();

            if (rs.next()) {
                administrador = new Administrador(
                        rs.getString("chrAdmCodigo"),
                        rs.getString("chrAdmLogin"),
                        rs.getString("chrAdmPassword"),
                        rs.getString("vchAdmNombres"),
                        rs.getString("vchAdmApellidos")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
        }
        return administrador;
    }
}
