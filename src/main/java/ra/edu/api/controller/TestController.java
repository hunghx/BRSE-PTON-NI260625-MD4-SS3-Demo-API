package ra.edu.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ra.edu.api.model.Student;
import ra.edu.api.service.TestService;

@RestController // đây là chú thích định nghĩa tầng controller
public class TestController { // Đây là nơi tiếp nhận các yêu cầu(Request) từ client gửi lên
    private TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }


    // định nghĩa các phương thức xử lý
    @RequestMapping(method = RequestMethod.GET, value = "/api/students")
    public String handleRequestGet(@RequestParam String studentName, @RequestParam String studentId){
        System.out.println("Request Param : "+studentName+"-"+studentId);
        System.out.println(testService.testHandleDataStudent());
        return "Đã nhận được yêu cầu GET gửi lên , đang tiến hành xử lý";

        // Client sẽ gửi yêu câu theo đường dẫn http://localhost:8080/api/students theo phương thức GET
        // Server sẽ gọi phương thức handleRequest và  trả về chuỗi thông báo cho Client
    }
     @RequestMapping(method = RequestMethod.POST, value = "/api/students")
    public String handleRequestPost(@RequestBody Student student){
        System.out.println("Request Param : "+student.getStudentName()+"-"+student.getStudentId());
        return "Đã nhận được yêu cầu POST gửi lên , đang tiến hành xử lý";

        // Client sẽ gửi yêu câu theo đường dẫn http://localhost:8080/api/students theo phương thức GET
        // Server sẽ gọi phương thức handleRequest và  trả về chuỗi thông báo cho Client
    }
     @RequestMapping(method = RequestMethod.PUT, value = "/api/students/{id}")
    public String handleRequestPut(@PathVariable String id){
         System.out.println("Request Param : "+id);
        return "Đã nhận được yêu cầu PUT gửi lên , đang tiến hành xử lý";

        // Client sẽ gửi yêu câu theo đường dẫn http://localhost:8080/api/students theo phương thức GET
        // Server sẽ gọi phương thức handleRequest và  trả về chuỗi thông báo cho Client
    }
     @RequestMapping(method = RequestMethod.DELETE, value = "/api/students")
    public String handleRequestDelete(){
        return "Đã nhận được yêu cầu DELETE gửi lên , đang tiến hành xử lý";

        // Client sẽ gửi yêu câu theo đường dẫn http://localhost:8080/api/students theo phương thức GET
        // Server sẽ gọi phương thức handleRequest và  trả về chuỗi thông báo cho Client
    }

    }
