package springboot;

import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class studentdao {

    @Autowired
    private DataSource dataSource;

    public void insertStudent(Std student) {

        try {

            Connection con =
                    dataSource.getConnection();

            String sql =
                    "INSERT INTO student(id,name) VALUES(?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, student.getid());

            ps.setString(2, student.getName());

            int rows = ps.executeUpdate();

            System.out.println(
                    rows + " row inserted");

            ps.close();

            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
