package tecsup.edu.pe.semana05.models.daos.impl;

import tecsup.edu.pe.semana05.models.daos.AdministradorDao;
import tecsup.edu.pe.semana05.models.entities.Administrador;
import tecsup.edu.pe.semana05.util.DBConn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdministradorDaoPreparedStatement implements AdministradorDao {

    private static final String SQL_SELECT =
            "SELECT * FROM administrador WHERE chrAdmLogin = ? AND chrAdmPassword = ?";

    @Override
    public Administrador validar(String user, String password) {
        Administrador administrador = null;

        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(SQL_SELECT)) {

            pst.setString(1, user);
            pst.setString(2, password);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    administrador = new Administrador();
                    administrador.setCodigo(rs.getString(1));     // chrAdmCodigo
                    administrador.setLogin(rs.getString(2));      // chrAdmLogin
                    administrador.setPassword(rs.getString(3));   // chrAdmPassword
                    administrador.setNombres(rs.getString(4));    // vchAdmNombres
                    administrador.setApellidos(rs.getString(5));  // vchAdmApellidos
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return administrador;
    }
}
