package a34;

import java.sql.Date;

public class Empleado {
    private int empno;
    private String ename;
    private String job;
    private Integer mgr;
    private Date hiredate;
    private int sal;
    private Integer comm;
    private int deptno;

    public Empleado(int empno, String ename, String job, Integer mgr, Date hiredate, int sal, Integer comm, int deptno) {
        this.empno = empno;
        this.ename = ename;
        this.job = job;
        this.mgr = mgr;
        this.hiredate = hiredate;
        this.sal = sal;
        this.comm = comm;
        this.deptno = deptno;
    }

    public int getEmpno() { return empno; }
    public String getEname() { return ename; }
    public String getJob() { return job; }
    public Integer getMgr() { return mgr; }
    public Date getHiredate() { return hiredate; }
    public int getSal() { return sal; }
    public Integer getComm() { return comm; }
    public int getDeptno() { return deptno; }

    @Override
    public String toString() {
        return String.format("%d - %s (%s) - Salario: %d - Dpto: %d", empno, ename, job, sal, deptno);
    }
}

