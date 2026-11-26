package ra.edu.api.repository;

import org.springframework.stereotype.Repository;
import ra.edu.api.model.Customer;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CustomerRepository {
    private static List<Customer> customers;
    static {
        customers = new ArrayList<>();
        customers.add(new Customer("KH001","Ho","Xuan Hung","hunghx@gmail.com","0947385846"));
        customers.add(new Customer("KH002","Lê","Phương Linh","linhlp@gmail.com","0947456746"));
        customers.add(new Customer("KH003","Nguyễn","Minh Đức","ducnm@gmail.com","0947956876"));
    }
    // Lấy danh sách
    public List<Customer> getCustomers() {
        return customers;
    }
    // Lấy thông tin chi tiết theo id
    public Customer getCustomerById(String id) {
        for (Customer customer : customers) {
            if (customer.getCustomerId().equals(id)){
                return customer;
            }
        }
        return null; // ko tìm thấy
    }
    // thêm mới
    public void addNewCustomer(Customer customer) {
        customers.add(customer);
    }
    // Cập nhật theo id
    public void updateCustomer(Customer customer, String id) {
        Customer cus = getCustomerById(id); // được lưu bên trong list
        if (cus != null){
            int index = customers.indexOf(cus);
            customers.set(index,customer ); // đối tượng chứa dữ liệu mới cập nhật
        }
    }

    // xóa theo id
    public void deleteCustomer(String id) {
        Customer cus = getCustomerById(id);
        if (cus != null){
            customers.remove(cus);
        }
    }

}
