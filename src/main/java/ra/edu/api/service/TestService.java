package ra.edu.api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.api.repository.TestRepository;

@Service
public class TestService {
    // Dependencies injection : tiêm đối tượng
   // @Autowired // tiêm thuộc tính mà ko cần khởi tạo
    private TestRepository testRepository;
    public TestService(TestRepository testRepository) {
        this.testRepository = testRepository;
    }

    public String testHandleDataStudent(){
        // Lấy được danh sách sinh viên
        System.out.println(testRepository.testGetDataStudents()); // in ra đã lấy đc dữ liệu
        // xử lý và trả về
        return "Đã xử lý dư liệu danh sách sinh viên ...";
    }
}
