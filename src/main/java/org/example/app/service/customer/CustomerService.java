package org.example.app.repository.customer;

import org.example.app.dto.CustomerDtoRequest;
import org.example.app.entity.Customer;
import org.example.app.repository.BaseRepository;
import org.example.app.service.BaseService;

import java.util.List;
import java.util.Optional;

public interface CustomerService extends BaseService<Customer, CustomerDtoRequest> {
    Customer create(CustomerDtoRequest request);
    List<Customer> fetchAll();
    Customer fetchById(Long id);
    Customer updateById(Long id, CustomerDtoRequest request);
    boolean deleteById(Long id);
    Customer getLastEntity();

    List<Customer> fetchByName(String name);
    List<Customer> fetchAllOrderBy(String orderBy);
}
