package ra.edu.api.service;

import org.springframework.stereotype.Service;
import ra.edu.api.model.Customer;
import ra.edu.api.repository.CustomerRepository;

import java.util.List;

@Service
public class CustomerService {
    private CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getCustomers() {
        return customerRepository.getCustomers();
    }
    public Customer getCustomerById(String id){
        return customerRepository.getCustomerById(id);
    }
    public void addNewCustomer(Customer customer){
        customerRepository.addNewCustomer(customer);
    }
    public void updateCustomer(String id,Customer customer){
        customerRepository.updateCustomer(customer,id);
    }

    public void deleteCustomer(String id){
        customerRepository.deleteCustomer(id);
    }
}
