package ra.edu.api.repository;

import org.springframework.stereotype.Repository;

@Repository // Bean ; là các đối tượng được khởi tạo sẵn và đc lưu trong spring
public class TestRepository {
    public String testGetDataStudents(){
        // tương tác Database thông qua JDBC
        return "Đã lấy được thông tin danh sách sinh viên";
    }
}
