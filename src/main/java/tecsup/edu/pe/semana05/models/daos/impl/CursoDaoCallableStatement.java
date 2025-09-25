package tecsup.edu.pe.semana05.models.daos.impl;

import tecsup.edu.pe.semana05.models.daos.CursoDao;
import tecsup.edu.pe.semana05.models.entities.Curso;
import tecsup.edu.pe.semana05.util.DBConn;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDaoCallableStatement implements CursoDao {
    @Override
    public List<Curso> finByRangeCreditos(int min, int max) {
        List<Curso> lista = new ArrayList<>();
        String sql = "SELECT * FROM curso WHERE intCurCreditos BETWEEN ? AND ?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, min);
            pst.setInt(2, max);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    Curso curso = new Curso(
                            rs.getString("chrCurCodigo"),
                            rs.getString("vchCurNombre"),
                            rs.getInt("intCurCreditos")
                    );
                    lista.add(curso);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;

    }

    @Override
    public List<Curso> findByNombre(String nombre) {
        List<Curso> lista = new ArrayList<>();
        String sql = "SELECT * FROM curso WHERE vchCurNombre LIKE ?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, "%" + nombre + "%");
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    Curso curso = new Curso(
                            rs.getString("chrCurCodigo"),
                            rs.getString("vchCurNombre"),
                            rs.getInt("intCurCreditos")
                    );
                    lista.add(curso);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public void create(Curso curso) {
        String sql = "{ call sp_ins_curso(?, ?, ?) }";
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(sql)) {

            cst.setString(1, curso.getCodigo());
            cst.setString(2, curso.getNombre());
            cst.setInt(3, curso.getCreditos());
            cst.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Curso find(String id) {
        Curso curso = null;
        String sql = "{ call sp_find_curso(?) }";
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(sql)) {

            cst.setString(1, id);
            try (ResultSet rs = cst.executeQuery()) {
                if (rs.next()) {
                    curso = new Curso(
                            rs.getString("chrCurCodigo"),
                            rs.getString("vchCurNombre"),
                            rs.getInt("intCurCreditos")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return curso;
    }

    @Override
    public List<Curso> findAll() {
        List<Curso> lista = new ArrayList<>();
        String sql = "{ call sp_findAll_curso() }";
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(sql);
             ResultSet rs = cst.executeQuery()) {

            while (rs.next()) {
                Curso curso = new Curso(
                        rs.getString("chrCurCodigo"),
                        rs.getString("vchCurNombre"),
                        rs.getInt("intCurCreditos")
                );
                lista.add(curso);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public void update(Curso curso) {
        String sql = "{ call sp_upd_curso(?, ?, ?) }";
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(sql)) {

            cst.setString(1, curso.getCodigo());
            cst.setString(2, curso.getNombre());
            cst.setInt(3, curso.getCreditos());
            cst.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(String id) {
        String sql = "{ call sp_del_curso(?) }";
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(sql)) {

            cst.setString(1, id);
            cst.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
