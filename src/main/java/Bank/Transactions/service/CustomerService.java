package Bank.Transactions.service;

import Bank.Transactions.dto.CustomerDTO;
import Bank.Transactions.entity.Customer;
import Bank.Transactions.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    public Customer createCustomer(CustomerDTO customerDTO) {
        Customer customer = new Customer();
        customer.setName(customerDTO.getName());
        customer.setFin(customerDTO.getFin());
        return customerRepository.save(customer);
    }
}
