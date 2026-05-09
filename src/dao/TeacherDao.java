package dao;

import model.teacher;
import until.BaseDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TeacherDao {
    /**
     * 添加教师
     * @param teacher 教师对象
     * @return 添加成功返回true，失败返回false
     */
    public boolean addTeacher(teacher teacher) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = BaseDao.getCon();
            String sql = "insert into teacher (teacherID,teacherName,teacherPassword,teacherSex,teacherBirthday,teacherTitle,teacherTel,teacherEmail) values(?,?,?,?,?,?,?,?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, teacher.getTeacherID());
            ps.setString(2, teacher.getTeacherName());
            ps.setString(3, teacher.getTeacherPassword());
            ps.setString(4, teacher.getTeacherSex());
            ps.setString(5, teacher.getTeacherBirthday());
            ps.setString(6, teacher.getTeacherTitle());
            ps.setString(7, teacher.getTeacherTel());
            ps.setString(8, teacher.getTeacherEmail());
            int a = ps.executeUpdate();
            if (a > 0) {
                System.out.println("教师添加成功");
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(null, ps, con);
        }
        return false;
    }

    /**
     * 删除教师
     * @param teacherID 教师ID
     * @return 删除成功返回true，失败返回false
     */
    public boolean deleteTeacher(String teacherID) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = BaseDao.getCon();
            String sql = "delete from teacher where teacherID=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, teacherID);
            int a = ps.executeUpdate();
            if (a > 0) {
                System.out.println("教师删除成功");
                return true;
            } else {
                System.out.println("教师删除失败，未找到该教师");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(null, ps, con);
        }
        return false;
    }

    /**
     * 查询所有教师
     */
    public void selectAllTeacher() {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = BaseDao.getCon();
            String sql = "select * from teacher";
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            System.out.println("教师ID\t\t教师姓名\t\t职称\t\t电话");
            System.out.println("------------------------------------------------------------");
            while (rs.next()) {
                System.out.println(rs.getString("teacherID") + "\t\t" + rs.getString("teacherName") + "\t\t" + rs.getString("teacherTitle") + "\t\t" + rs.getString("teacherTel"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, ps, con);
        }
    }

    /**
     * 修改教师信息
     * @param teacher 教师对象
     * @return 修改成功返回true，失败返回false
     */
    public boolean updateTeacher(teacher teacher) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = BaseDao.getCon();
            String sql = "update teacher set teacherName=?,teacherPassword=?,teacherSex=?,teacherBirthday=?,teacherTitle=?,teacherTel=?,teacherEmail=? where teacherID=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, teacher.getTeacherName());
            ps.setString(2, teacher.getTeacherPassword());
            ps.setString(3, teacher.getTeacherSex());
            ps.setString(4, teacher.getTeacherBirthday());
            ps.setString(5, teacher.getTeacherTitle());
            ps.setString(6, teacher.getTeacherTel());
            ps.setString(7, teacher.getTeacherEmail());
            ps.setString(8, teacher.getTeacherID());
            int a = ps.executeUpdate();
            if (a > 0) {
                System.out.println("教师信息修改成功");
                return true;
            } else {
                System.out.println("教师信息修改失败，未找到该教师");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(null, ps, con);
        }
        return false;
    }

    /**
     * 根据教师ID查询教师
     * @param teacherID 教师ID
     * @return 教师对象，不存在返回null
     */
    public teacher getTeacherById(String teacherID) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = BaseDao.getCon();
            String sql = "select * from teacher where teacherID=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, teacherID);
            rs = ps.executeQuery();
            if (rs.next()) {
                teacher teacher = new teacher();
                teacher.setId(rs.getInt("id"));
                teacher.setTeacherID(rs.getString("teacherID"));
                teacher.setTeacherName(rs.getString("teacherName"));
                teacher.setTeacherPassword(rs.getString("teacherPassword"));
                teacher.setTeacherSex(rs.getString("teacherSex"));
                teacher.setTeacherBirthday(rs.getString("teacherBirthday"));
                teacher.setTeacherTitle(rs.getString("teacherTitle"));
                teacher.setTeacherTel(rs.getString("teacherTel"));
                teacher.setTeacherEmail(rs.getString("teacherEmail"));
                return teacher;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, ps, con);
        }
        return null;
    }

    /**
     * 关闭数据库资源
     * @param rs ResultSet对象
     * @param ps PreparedStatement对象
     * @param con Connection对象
     */
    private void closeResources(ResultSet rs, PreparedStatement ps, Connection con) {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (con != null) con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
