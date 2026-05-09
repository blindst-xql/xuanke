package dao;

import model.teach;
import until.BaseDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TeachDao {
    /**
     * 添加授课记录
     * @param teach 授课对象
     * @return 添加成功返回true，失败返回false
     */
    public boolean addTeach(teach teach) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = BaseDao.getCon();
            String sql = "insert into teach (teacherID,courseID,teachDate) values(?,?,?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, teach.getTeacherID());
            ps.setString(2, teach.getCourseID());
            ps.setString(3, teach.getTeachDate());
            int a = ps.executeUpdate();
            if (a > 0) {
                System.out.println("授课记录添加成功");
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
     * 删除授课记录
     * @param teacherID 教师ID
     * @param courseID 课程ID
     * @return 删除成功返回true，失败返回false
     */
    public boolean deleteTeach(String teacherID, String courseID) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = BaseDao.getCon();
            String sql = "delete from teach where teacherID=? and courseID=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, teacherID);
            ps.setString(2, courseID);
            int a = ps.executeUpdate();
            if (a > 0) {
                System.out.println("授课记录删除成功");
                return true;
            } else {
                System.out.println("授课记录删除失败，未找到该记录");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(null, ps, con);
        }
        return false;
    }

    /**
     * 查询所有授课记录
     */
    public void selectAllTeach() {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = BaseDao.getCon();
            String sql = "select * from teach";
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            System.out.println("教师ID\t\t课程ID\t\t授课日期");
            System.out.println("----------------------------------------");
            while (rs.next()) {
                System.out.println(rs.getString("teacherID") + "\t\t" + rs.getString("courseID") + "\t\t" + rs.getString("teachDate"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, ps, con);
        }
    }

    /**
     * 修改授课记录
     * @param teach 授课对象
     * @return 修改成功返回true，失败返回false
     */
    public boolean updateTeach(teach teach) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = BaseDao.getCon();
            String sql = "update teach set teachDate=? where teacherID=? and courseID=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, teach.getTeachDate());
            ps.setString(2, teach.getTeacherID());
            ps.setString(3, teach.getCourseID());
            int a = ps.executeUpdate();
            if (a > 0) {
                System.out.println("授课记录修改成功");
                return true;
            } else {
                System.out.println("授课记录修改失败，未找到该记录");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(null, ps, con);
        }
        return false;
    }

    /**
     * 根据教师ID和课程ID查询授课记录
     * @param teacherID 教师ID
     * @param courseID 课程ID
     * @return 授课对象，不存在返回null
     */
    public teach getTeachById(String teacherID, String courseID) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = BaseDao.getCon();
            String sql = "select * from teach where teacherID=? and courseID=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, teacherID);
            ps.setString(2, courseID);
            rs = ps.executeQuery();
            if (rs.next()) {
                teach teach = new teach();
                teach.setId(rs.getInt("id"));
                teach.setTeacherID(rs.getString("teacherID"));
                teach.setCourseID(rs.getString("courseID"));
                teach.setTeachDate(rs.getString("teachDate"));
                return teach;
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
