package a34;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoCRUD {
    
    public void insertar(Empleado e) {
        String sql = "INSERT INTO emp (EMPNO, ENAME, JOB, MGR, HIREDATE, SAL, COMM, DEPTNO) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionJDBC.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, e.getEmpno());
            ps.setString(2, e.getEname());
            ps.setString(3, e.getJob());
            if (e.getMgr() != null) ps.setInt(4, e.getMgr());
            else ps.setNull(4, java.sql.Types.INTEGER);
            ps.setDate(5, e.getHiredate());
            ps.setInt(6, e.getSal());
            if (e.getComm() != null) ps.setInt(7, e.getComm());
            else ps.setNull(7, java.sql.Types.INTEGER);
            ps.setInt(8, e.getDeptno());
            ps.executeUpdate();
            System.out.println("Empleado insertado");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List<Empleado> listar() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM emp";
        try (Connection conn = ConexionJDBC.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Empleado(
                        rs.getInt("EMPNO"),
                        rs.getString("ENAME"),
                        rs.getString("JOB"),
                        rs.getInt("MGR"),
                        rs.getDate("HIREDATE"),
                        rs.getInt("SAL"),
                        rs.getInt("COMM"),
                        rs.getInt("DEPTNO")
                ));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public void actualizarSalario(int empno, int nuevoSalario) {
        String sql = "UPDATE emp SET SAL = ? WHERE EMPNO = ?";
        try (Connection conn = ConexionJDBC.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nuevoSalario);
            ps.setInt(2, empno);
            int filas = ps.executeUpdate();
            if (filas > 0)
                System.out.println("Salario actualizado");
            else
                System.out.println("Empleado no encontrado");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void eliminar(int empno) {
        String sql = "DELETE FROM emp WHERE EMPNO = ?";
        try (Connection conn = ConexionJDBC.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, empno);
            int filas = ps.executeUpdate();
            if (filas > 0)
                System.out.println("Empleado eliminado");
            else
                System.out.println("Empleado no encontrado");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
    public List<Empleado> buscarPorNombre(String nombre) {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT e.*, d.DNAME FROM emp e JOIN dept d ON e.DEPTNO = d.DEPTNO WHERE e.ENAME LIKE ?";
        try (Connection conn = ConexionJDBC.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + nombre + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Empleado e = new Empleado(
                    rs.getInt("EMPNO"),
                    rs.getString("ENAME"),
                    rs.getString("JOB"),
                    rs.getInt("MGR"),
                    rs.getDate("HIREDATE"),
                    rs.getInt("SAL"),
                    rs.getInt("COMM"),
                    rs.getInt("DEPTNO")
                );
                System.out.println(e + " - Departamento: " + rs.getString("DNAME"));
                lista.add(e);
            }
        } catch (SQLException ex) {
           ex.printStackTrace();
        }
        return lista;
    }

}

