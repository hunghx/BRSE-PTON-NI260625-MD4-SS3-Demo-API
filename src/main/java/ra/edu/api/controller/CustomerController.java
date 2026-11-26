package ra.edu.api.controller;

import org.springframework.web.bind.annotation.*;
import ra.edu.api.model.Customer;
import ra.edu.api.service.CustomerService;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // Lấy danh sách khách hàng
//    @RequestMapping(method = RequestMethod.GET)
    @GetMapping
    public List<Customer> getCustomers() {
        return customerService.getCustomers();
    }
    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable String id){
        return customerService.getCustomerById(id);
    }

    @PostMapping
    public String addCustomer(@RequestBody Customer customer){
        customerService.addNewCustomer(customer);
        return "Thêm khách hàng thành công !!";
    }

    @PutMapping("/{id}")
    public String updateCustomer(@PathVariable String id , @RequestBody Customer updatedCustomer){
        customerService.updateCustomer(id,updatedCustomer);
        return "Cập nhật thành công khách hàng có id là "+id;
    }
    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable String id){
        customerService.deleteCustomer(id);
        return "Đã xóa thành công khách hàng có id = "+id;
    }
}
